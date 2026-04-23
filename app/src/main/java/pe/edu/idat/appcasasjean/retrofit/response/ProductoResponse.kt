package pe.edu.idat.appcasasjean.retrofit.response

data class ProductoResponse(
    val id: Int,
    val title: String,
    val price: Double,
    val category: String,
    val thumbnail: String
)