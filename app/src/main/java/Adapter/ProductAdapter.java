package Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.khothngminh.R;
import model.Product;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.VH> {

    public List<Product> products = new ArrayList<>();
    private OnItemActionListener listener;

    // Interface để xử lý hành động từ Activity/Fragment
    public interface OnItemActionListener {
        void onEdit(Product product);
        void onDelete(Product product);
        void onStockChange(Product product);
    }

    // Constructor
    public ProductAdapter(OnItemActionListener listener) {
        this.listener = listener;
    }

    // Cập nhật danh sách sản phẩm
    public void setProducts(List<Product> list) {
        products = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);
        return new VH(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Product product = products.get(position);

        holder.tvName.setText(product.getName());
        holder.tvSku.setText(product.getSku());

        // Hiển thị giá tiền Việt chuẩn
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        holder.tvPrice.setText(nf.format(product.getPrice()));

        // Hiển thị số lượng
        holder.tvQty.setText(String.valueOf(product.getQuantity()));

        // Bắt sự kiện nút
        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) listener.onEdit(product);
        });
        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onDelete(product);
        });
        holder.btnStock.setOnClickListener(v -> {
            if (listener != null) listener.onStockChange(product);
        });
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    // ViewHolder
    static class VH extends RecyclerView.ViewHolder {
        TextView tvName, tvSku, tvPrice, tvQty;
        ImageButton btnEdit, btnDelete, btnStock;

        public VH(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvPName);
            tvSku = itemView.findViewById(R.id.tvPSku);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvQty = itemView.findViewById(R.id.tvPQuantity);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnStock = itemView.findViewById(R.id.btnStock);
        }
    }
}
