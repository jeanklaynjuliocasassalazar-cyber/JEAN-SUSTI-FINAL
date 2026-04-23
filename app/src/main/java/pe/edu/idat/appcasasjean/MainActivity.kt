package pe.edu.idat.appcasasjean

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import pe.edu.idat.appcasasjean.databinding.ActivityMainBinding
import pe.edu.idat.appcasasjean.db.MascotaRoomDatabase
import pe.edu.idat.appcasasjean.db.entity.MascotaEntity
import pe.edu.idat.appcasasjean.view.HomeActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnGuardar.setOnClickListener {
            guardarMascota()
        }

        binding.btnIngresar.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }
    }

    private fun guardarMascota() {
        val codigo = binding.etCodigo.text.toString().trim()
        val nombre = binding.etNombre.text.toString().trim()
        val tipo = binding.etTipo.text.toString().trim()
        val edadTexto = binding.etEdad.text.toString().trim()

        if (codigo.isEmpty()) {
            binding.etCodigo.requestFocus()
            Toast.makeText(this, "Ingrese código", Toast.LENGTH_SHORT).show()
            return
        }

        if (nombre.isEmpty()) {
            binding.etNombre.requestFocus()
            Toast.makeText(this, "Ingrese nombre", Toast.LENGTH_SHORT).show()
            return
        }

        if (tipo.isEmpty()) {
            binding.etTipo.requestFocus()
            Toast.makeText(this, "Ingrese tipo", Toast.LENGTH_SHORT).show()
            return
        }

        if (edadTexto.isEmpty()) {
            binding.etEdad.requestFocus()
            Toast.makeText(this, "Ingrese edad", Toast.LENGTH_SHORT).show()
            return
        }

        val edad = edadTexto.toInt()

        if (edad <= 0) {
            binding.etEdad.requestFocus()
            Toast.makeText(this, "La edad debe ser mayor a 0", Toast.LENGTH_SHORT).show()
            return
        }

        Thread {
            val db = MascotaRoomDatabase.getDatabase(applicationContext)
            val mascotaExistente = db.mascotaDao().buscarPorCodigo(codigo)

            if (mascotaExistente != null) {
                runOnUiThread {
                    binding.etCodigo.requestFocus()
                    Toast.makeText(this, "El código ya existe", Toast.LENGTH_SHORT).show()
                }
            } else {
                val mascota = MascotaEntity(
                    codigo = codigo,
                    nombre = nombre,
                    tipo = tipo,
                    edad = edad
                )

                db.mascotaDao().insertar(mascota)

                runOnUiThread {
                    limpiarCampos()
                    Toast.makeText(this, "Mascota registrada correctamente", Toast.LENGTH_SHORT).show()
                }
            }
        }.start()
    }

    private fun limpiarCampos() {
        binding.etCodigo.setText("")
        binding.etNombre.setText("")
        binding.etTipo.setText("")
        binding.etEdad.setText("")
        binding.etCodigo.requestFocus()
    }
}