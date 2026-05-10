package com.example.siakad;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class NilaiMataKuliahAdapter extends RecyclerView.Adapter<NilaiMataKuliahAdapter.ViewHolder> {

    private Context context;
    private List<NilaiMataKuliah> nilaiMataKuliahList;

    public NilaiMataKuliahAdapter(Context context, List<NilaiMataKuliah> nilaiMataKuliahList) {
        this.context = context;
        this.nilaiMataKuliahList = nilaiMataKuliahList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_nilai_mata_kuliah, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        NilaiMataKuliah nilai = nilaiMataKuliahList.get(position);

        holder.tvKodeMk.setText(nilai.getKodeMk());
        holder.tvNamaMk.setText(nilai.getNamaMk());
        holder.tvSks.setText(nilai.getSks());
        holder.tvKelas.setText(nilai.getKelas());
        holder.tvNilaiUts.setText(nilai.getNilaiUts());
        holder.tvNilaiAkhir.setText(nilai.getNilaiAkhir());
    }

    @Override
    public int getItemCount() {
        return nilaiMataKuliahList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvKodeMk, tvNamaMk, tvSks, tvKelas, tvNilaiUts, tvNilaiAkhir;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvKodeMk = itemView.findViewById(R.id.tvKodeMk);
            tvNamaMk = itemView.findViewById(R.id.tvNamaMk);
            tvSks = itemView.findViewById(R.id.tvSks);
            tvKelas = itemView.findViewById(R.id.tvKelas);
            tvNilaiUts = itemView.findViewById(R.id.tvNilaiUts);
            tvNilaiAkhir = itemView.findViewById(R.id.tvNilaiAkhir);
        }
    }
}