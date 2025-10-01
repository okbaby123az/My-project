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

import java.util.ArrayList;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.VH> {
    private List<Product> products = new ArrayList<>();
    private OnItemActionListener listener;

    public interface OnItemActionListener {
        void onEdit(Product product);
        void onDelete(Product product);
        void onStockChange(Product product);
    }

    public ProductAdapter(OnItemActionListener l) { this.listener = l; }

    public void setProducts(List<Product> list) {
        products = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Product p = products.get(position);
        holder.tvName.setText(p.getName());
        holder.tvSku.setText(p.getSku());
        holder.tvQty.setText(String.valueOf(p.getQuantity()));
        holder.btnEdit.setOnClickListener(v -> listener.onEdit(p));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(p));
        holder.btnStock.setOnClickListener(v -> listener.onStockChange(p));
    }

    @Override public int getItemCount() { return products.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvName, tvSku, tvQty;
        ImageButton btnEdit, btnDelete, btnStock;
        VH(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvPName);
            tvSku = itemView.findViewById(R.id.tvPSku);
            tvQty = itemView.findViewById(R.id.tvPQuantity);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnStock = itemView.findViewById(R.id.btnStock);
        }
    }
}

