package com.example.khothngminh.UI

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.khothngminh.R
import com.example.khothngminh.model.Product
import com.example.khothngminh.Adapter.ProductAdapter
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

        // dữ liệu mẫu
        productList = mutableListOf(
            Product(id = 1, name = "iPhone 15",sku = 101, quantity = 10, price = 30000.0),
            Product(id = 2, name = "Samsung S24",sku = 102, quantity = 5, price = 22000.0)
        )

        // set adapter
        adapter = ProductAdapter(productList)
        rvProducts.layoutManager = LinearLayoutManager(this)
        rvProducts.adapter = adapter
    }
}
