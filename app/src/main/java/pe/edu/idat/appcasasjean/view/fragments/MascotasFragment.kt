package pe.edu.idat.appcasasjean.view.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import pe.edu.idat.appcasasjean.adapter.MascotaAdapter
import pe.edu.idat.appcasasjean.databinding.FragmentMascotasBinding
import pe.edu.idat.appcasasjean.db.MascotaRoomDatabase

class MascotasFragment : Fragment() {

    private var _binding: FragmentMascotasBinding? = null
    private val binding get() = _binding!!

    private lateinit var mascotaAdapter: MascotaAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMascotasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        mascotaAdapter = MascotaAdapter(emptyList())

        binding.rvMascotas.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMascotas.adapter = mascotaAdapter

        val db = MascotaRoomDatabase.getDatabase(requireContext())
        db.mascotaDao().listarMascotas().observe(viewLifecycleOwner, Observer { lista ->
            mascotaAdapter.actualizarLista(lista)
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}