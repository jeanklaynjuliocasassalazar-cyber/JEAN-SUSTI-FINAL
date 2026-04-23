package pe.edu.idat.appcasasjean.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import pe.edu.idat.appcasasjean.databinding.ItemMascotaBinding
import pe.edu.idat.appcasasjean.db.entity.MascotaEntity

class MascotaAdapter(
    private var lista: List<MascotaEntity>
) : RecyclerView.Adapter<MascotaAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemMascotaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMascotaBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]

        holder.binding.tvCodigo.text = "Código: ${item.codigo}"
        holder.binding.tvNombre.text = "Nombre: ${item.nombre}"
        holder.binding.tvTipo.text = "Tipo: ${item.tipo}"
        holder.binding.tvEdad.text = "Edad: ${item.edad}"
    }

    override fun getItemCount(): Int = lista.size

    fun actualizarLista(nuevaLista: List<MascotaEntity>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }
}