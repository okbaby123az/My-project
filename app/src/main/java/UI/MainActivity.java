package UI;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.khothngminh.R;
import Adapter.ProductAdapter;
import db.DBHelper;
import model.Product;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity implements ProductAdapter.OnItemActionListener {
    private DBHelper db;
    private ProductAdapter adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DBHelper(this);

        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) RecyclerView rv = findViewById(R.id.recyclerViewProducts);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductAdapter(this);
        rv.setAdapter(adapter);

        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) FloatingActionButton fabHistory = findViewById(R.id.fabHistory);

        fabAdd.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AddProductActivity.class)));
        fabHistory.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, TransactionHistoryActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProducts();
    }

    private void loadProducts() {
        List<Product> list = db.getAllProducts();
        adapter.setProducts(list);
    }

    // ProductAdapter callbacks
    @Override
    public void onEdit(Product product) {
        Intent it = new Intent(this, AddProductActivity.class);
        it.putExtra("productId", product.getId());
        startActivity(it);
    }

    @Override
    public void onDelete(Product product) {
        db.deleteProduct(product.getId());
        loadProducts();
    }

    @Override
    public void onStockChange(Product product) {
        // open stock dialog
        StockDialog dialog = new StockDialog(this, product, db, () -> loadProducts());
        dialog.show();
    }
}

