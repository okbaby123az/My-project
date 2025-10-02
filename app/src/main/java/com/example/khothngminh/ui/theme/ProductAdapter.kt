package com.example.khothngminh.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.khothngminh.R
import com.example.khothngminh.model.Product

class ProductAdapter(
    private val productList: List<Product>,
    private val listener: OnItemActionListener? = null // listener optional
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    interface OnItemActionListener {
        fun onEdit(product: Product)
        fun onDelete(product: Product)
        fun onStockChange(product: Product)
    }

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvPName)
        val tvSku: TextView = itemView.findViewById(R.id.tvPSku)
        val tvQuantity: TextView = itemView.findViewById(R.id.tvPQuantity)
        val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        val btnEdit: ImageButton = itemView.findViewById(R.id.btnEdit)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
        val btnStock: ImageButton = itemView.findViewById(R.id.btnStock)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]

        holder.tvName.text = product.name
        holder.tvSku.text = "SKU: ${product.sku}"
        holder.tvQuantity.text = "Số lượng: ${product.quantity}"

        // Hiển thị giá tiền với 2 chữ số thập phân
        holder.tvPrice.text = "Giá: %.2f đ".format(product.price)

        // Xử lý sự kiện nút
        holder.btnEdit.setOnClickListener { listener?.onEdit(product) }
        holder.btnDelete.setOnClickListener { listener?.onDelete(product) }
        holder.btnStock.setOnClickListener { listener?.onStockChange(product) }
    }

    override fun getItemCount(): Int = productList.size
}
