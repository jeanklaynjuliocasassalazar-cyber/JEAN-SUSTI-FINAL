package pe.edu.idat.appcasasjean.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import pe.edu.idat.appcasasjean.databinding.ItemApiBinding
import pe.edu.idat.appcasasjean.retrofit.response.ProductoResponse

class ProductoAdapter(
    private val lista: List<ProductoResponse>
) : RecyclerView.Adapter<ProductoAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemApiBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemApiBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]

        holder.binding.tvTitle.text = item.title
        holder.binding.tvPrice.text = "Precio: ${item.price}"
        holder.binding.tvCategory.text = "Categoría: ${item.category}"

        Glide.with(holder.itemView.context)
            .load(item.thumbnail)
            .into(holder.binding.ivApi)
    }

    override fun getItemCount(): Int = lista.size
}