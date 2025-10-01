package UI;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.example.khothngminh.R;
import db.DBHelper;
import model.Product;

public class AddProductActivity extends AppCompatActivity {
    private EditText etName, etSku, etQty, etMin, etPrice, etLocation;
    private DBHelper db;
    private int editingId = -1;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        db = new DBHelper(this);

        etName = findViewById(R.id.etName);
        etSku = findViewById(R.id.etSku);
        etQty = findViewById(R.id.etQty);
        etMin = findViewById(R.id.etMin);
        etPrice = findViewById(R.id.etPrice);
        etLocation = findViewById(R.id.etLocation);
        Button btnSave = findViewById(R.id.btnSave);

        if (getIntent() != null && getIntent().hasExtra("productId")) {
            editingId = getIntent().getIntExtra("productId", -1);
            if (editingId != -1) {
                Product p = db.getProductById(editingId);
                if (p != null) {
                    etName.setText(p.getName());
                    etSku.setText(p.getSku());
                    etQty.setText(String.valueOf(p.getQuantity()));
                    etMin.setText(String.valueOf(p.getMinQuantity()));
                    etPrice.setText(String.valueOf(p.getPrice()));
                    etLocation.setText(p.getLocation());
                }
            }
        }

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (TextUtils.isEmpty(name)) { etName.setError("Bắt buộc"); return; }
            String sku = etSku.getText().toString().trim();
            int qty = TextUtils.isEmpty(etQty.getText().toString()) ? 0 : Integer.parseInt(etQty.getText().toString());
            int min = TextUtils.isEmpty(etMin.getText().toString()) ? 0 : Integer.parseInt(etMin.getText().toString());
            double price = TextUtils.isEmpty(etPrice.getText().toString()) ? 0 : Double.parseDouble(etPrice.getText().toString());
            String loc = etLocation.getText().toString().trim();

            Product p = new Product(name, sku, qty, min, price, loc);
            if (editingId == -1) {
                db.insertProduct(p);
            } else {
                p.setId(editingId);
                db.updateProduct(p);
            }
            finish();
        });
    }
}

