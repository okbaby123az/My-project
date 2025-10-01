package UI;

import android.app.Dialog;
import android.content.Context;
import android.widget.*;
import com.example.khothngminh.R;
import db.DBHelper;
import model.Product;

public class StockDialog extends Dialog {
    public interface OnChanged { void onChanged(); }

    public StockDialog(Context ctx, Product product, DBHelper db, OnChanged cb) {
        super(ctx);
        setContentView(R.layout.dialog_stock);

        TextView tvTitle = findViewById(R.id.tvTitle);
        EditText etQuantity = findViewById(R.id.etQuantity);
        Button btnConfirm = findViewById(R.id.btnConfirm);
        Button btnCancel = findViewById(R.id.btnCancel);

        tvTitle.setText("Stock - " + product.getName());

        btnConfirm.setOnClickListener(v -> {
            String s = etQuantity.getText().toString().trim();
            if (s.isEmpty()) { etQuantity.setError("Nhập số lượng"); return; }
            int q = Integer.parseInt(s);
            boolean ok = db.stockChange(product.getId(), product.getName(), "IN", q);
            if (ok) { Toast.makeText(ctx, "Nhập kho thành công", Toast.LENGTH_SHORT).show(); cb.onChanged(); dismiss(); }
            else Toast.makeText(ctx, "Thất bại", Toast.LENGTH_SHORT).show();
        });

        btnCancel.setOnClickListener(v -> {
            String s = etQuantity.getText().toString().trim();
            if (s.isEmpty()) { etQuantity.setError("Nhập số lượng"); return; }
            int q = Integer.parseInt(s);
            boolean ok = db.stockChange(product.getId(), product.getName(), "OUT", q);
            if (ok) { Toast.makeText(ctx, "Xuất kho thành công", Toast.LENGTH_SHORT).show(); cb.onChanged(); dismiss(); }
            else Toast.makeText(ctx, "Thất bại", Toast.LENGTH_SHORT).show();
        });
    }
}

