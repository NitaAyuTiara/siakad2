package com.example.siakad;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MataKuliahAdapter extends RecyclerView.Adapter<MataKuliahAdapter.ViewHolder> {

    private Context context;
    private List<MatakuliahActivity> mataKuliahList;

    public MataKuliahAdapter(Context context, List<MatakuliahActivity> mataKuliahList) {
        this.context = context;
        this.mataKuliahList = mataKuliahList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_mata_kuliah, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MatakuliahActivity mk = mataKuliahList.get(position);

        holder.tvKodeMk.setText(mk.getKodeMk());
        holder.tvNamaMk.setText(mk.getNamaMk());
        holder.tvSks.setText(mk.getSks());
        holder.tvKelas.setText(mk.getKelas());
        holder.tvJadwal.setText(mk.getJadwal());
        holder.tvDosen.setText(mk.getDosenPengampu());
    }

    @Override
    public int getItemCount() {
        return mataKuliahList.size();
    }

    public interface OnItemClickListener {
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvKodeMk, tvNamaMk, tvSks, tvKelas, tvJadwal, tvDosen;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvKodeMk = itemView.findViewById(R.id.tvKodeMk);
            tvNamaMk = itemView.findViewById(R.id.tvNamaMk);
            tvSks = itemView.findViewById(R.id.tvSks);
            tvKelas = itemView.findViewById(R.id.tvKelas);
            tvJadwal = itemView.findViewById(R.id.tvJadwal);
            tvDosen = itemView.findViewById(R.id.tvDosen);
        }
    }
}