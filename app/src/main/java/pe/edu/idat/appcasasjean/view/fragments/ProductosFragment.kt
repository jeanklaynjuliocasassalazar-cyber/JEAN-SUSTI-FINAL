package pe.edu.idat.appcasasjean.view.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import pe.edu.idat.appcasasjean.adapter.ProductoAdapter
import pe.edu.idat.appcasasjean.databinding.FragmentApiBinding
import pe.edu.idat.appcasasjean.retrofit.ClienteRetrofit
import pe.edu.idat.appcasasjean.retrofit.response.ProductosResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ProductosFragment : Fragment() {

    private var _binding: FragmentApiBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentApiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvApi.layoutManager = LinearLayoutManager(requireContext())
        obtenerProductos()
    }

    private fun obtenerProductos() {
        ClienteRetrofit.retrofitService.obtenerProductos().enqueue(object : Callback<ProductosResponse> {
            override fun onResponse(call: Call<ProductosResponse>, response: Response<ProductosResponse>) {
                if (response.isSuccessful) {
                    val listaFiltrada = response.body()?.products?.filter { it.price > 100 } ?: emptyList()
                    binding.rvApi.adapter = ProductoAdapter(listaFiltrada)
                }
            }

            override fun onFailure(call: Call<ProductosResponse>, t: Throwable) {
                Toast.makeText(requireContext(), "Error al consumir API", Toast.LENGTH_SHORT).show()
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}