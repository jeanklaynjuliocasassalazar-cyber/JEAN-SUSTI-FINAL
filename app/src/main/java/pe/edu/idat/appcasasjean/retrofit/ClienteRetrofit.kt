package pe.edu.idat.appcasasjean.retrofit

import okhttp3.OkHttpClient
import pe.edu.idat.appcasasjean.retrofit.api.ProductoService
import pe.edu.idat.appcasasjean.util.Constantes
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ClienteRetrofit {

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(1, TimeUnit.MINUTES)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    private fun buildRetrofit() = Retrofit.Builder()
        .baseUrl(Constantes.URL_BASE)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val retrofitService: ProductoService by lazy {
        buildRetrofit().create(ProductoService::class.java)
    }
}