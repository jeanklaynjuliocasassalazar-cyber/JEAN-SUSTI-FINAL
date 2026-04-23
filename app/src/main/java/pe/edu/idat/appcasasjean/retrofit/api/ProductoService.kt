package pe.edu.idat.appcasasjean.retrofit.api

import pe.edu.idat.appcasasjean.retrofit.response.ProductosResponse
import retrofit2.Call
import retrofit2.http.GET

interface ProductoService {

    @GET("products")
    fun obtenerProductos(): Call<ProductosResponse>
}