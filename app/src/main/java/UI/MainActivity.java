package UI;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.khothngminh.R;
import Adapter.ProductAdapter;
import model.Product;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements ProductAdapter.OnItemActionListener {

    private ProductAdapter adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView rv = findViewById(R.id.recyclerViewProducts);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ProductAdapter(this);
        rv.setAdapter(adapter);

        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);
        fabAdd.setOnClickListener(v -> addSampleProduct());

        loadProducts();
    }

    private void loadProducts() {
        List<Product> list = new ArrayList<>();
        list.add(new Product("Sản phẩm A", "SKU001", 10, 2, 12000.5, "Kệ 1"));
        list.add(new Product("Sản phẩm B", "SKU002", 5, 1, 35000, "Kệ 2"));
        list.add(new Product("Sản phẩm C", "SKU003", 8, 1, 7890, "Kệ 3"));

        adapter.setProducts(list);
    }

    private void addSampleProduct() {
        List<Product> current = new ArrayList<>(adapter.products);
        int nextId = current.size() + 1;
        current.add(new Product("Sản phẩm mới " + nextId, "SKU00" + nextId, 3, 1, 15000, "Kệ 4"));
        adapter.setProducts(current);
    }

    @Override
    public void onEdit(Product product) { }

    @Override
    public void onDelete(Product product) {
        List<Product> current = new ArrayList<>(adapter.products);
        current.remove(product);
        adapter.setProducts(current);
    }

    @Override
    public void onStockChange(Product product) { }
}
