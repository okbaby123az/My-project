package Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.khothngminh.R;
import model.StockTransaction;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.VH> {
    private List<StockTransaction> list = new ArrayList<>();
    private SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm");

    public void setTransactions(List<StockTransaction> data) {
        list = data;
        notifyDataSetChanged();
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_transaction, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        StockTransaction t = list.get(position);
        holder.tvName.setText(t.getProductName());
        holder.tvType.setText(t.getType());
        holder.tvQty.setText(String.valueOf(t.getQuantity()));
        holder.tvTime.setText(df.format(new Date(t.getTimestamp())));
    }

    @Override public int getItemCount() { return list.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvName, tvType, tvQty, tvTime;
        VH(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvPName);
            tvType = itemView.findViewById(R.id.tvPType);
            tvQty = itemView.findViewById(R.id.tvPQuantity);
            tvTime = itemView.findViewById(R.id.tvTTime);
        }
    }
}

