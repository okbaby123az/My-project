package com.example.khothngminh.UI

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.khothngminh.Adapter.ProductAdapter
import com.example.khothngminh.model.Product
import com.example.khothngminh.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var rvProducts: RecyclerView
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var adapter: ProductAdapter
    private lateinit var productList: MutableList<Product>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvProducts = findViewById(R.id.recyclerViewProducts)
        fabAdd = findViewById(R.id.fabAdd)

        // Dữ liệu mẫu
        productList = mutableListOf(
            Product(id = 1, name = "iPhone 15", sku = 101, quantity = 10, price = 30000.0),
            Product(id = 2, name = "Samsung S24", sku = 102, quantity = 5, price = 22000.0),
            Product(id = 3, name = "Xiaomi 13", sku = 103, quantity = 8, price = 18000.0)
        )

        // Adapter với listener
        adapter = ProductAdapter(productList, object : ProductAdapter.OnItemActionListener {
            override fun onEdit(product: Product) {
                Toast.makeText(this@MainActivity, "Edit ${product.name}", Toast.LENGTH_SHORT).show()
            }

            override fun onDelete(product: Product) {
                productList.remove(product)
                adapter.notifyDataSetChanged()
                Toast.makeText(this@MainActivity, "Deleted ${product.name}", Toast.LENGTH_SHORT).show()
            }

            override fun onStockChange(product: Product) {
                Toast.makeText(this@MainActivity, "Change stock for ${product.name}", Toast.LENGTH_SHORT).show()
            }
        })

        rvProducts.layoutManager = LinearLayoutManager(this)
        rvProducts.adapter = adapter

        // Nút thêm sản phẩm (hiện Toast ví dụ)
        fabAdd.setOnClickListener {
            Toast.makeText(this, "Add new product clicked", Toast.LENGTH_SHORT).show()
        }
    }
}
