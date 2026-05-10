package com.example.siakad;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class KhsActivity extends AppCompatActivity {

    private ImageView ivBack, ivNotification;
    private RecyclerView rvNilaiMataKuliah;
    private MaterialButton btnCetakPdf;
    private NilaiMataKuliahAdapter adapter;
    private List<NilaiMataKuliah> nilaiMataKuliahList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_khs);

        initViews();
        setupRecyclerView();
        loadNilaiMataKuliahData();
        setupClickListeners();
    }

    private void initViews() {
        ivBack = findViewById(R.id.ivBack);
        ivNotification = findViewById(R.id.ivNotification);
        rvNilaiMataKuliah = findViewById(R.id.rvNilaiMataKuliah);
        btnCetakPdf = findViewById(R.id.btnCetakPdf);
    }

    private void setupRecyclerView() {
        nilaiMataKuliahList = new ArrayList<>();
        adapter = new NilaiMataKuliahAdapter(this, nilaiMataKuliahList);
        rvNilaiMataKuliah.setLayoutManager(new LinearLayoutManager(this));
        rvNilaiMataKuliah.setAdapter(adapter);
    }

    private void loadNilaiMataKuliahData() {
        // Data nilai mata kuliah
        nilaiMataKuliahList.add(new NilaiMataKuliah("CS301", "Pemrograman Web Lanjut", "3", "A", "B", "A"));
        nilaiMataKuliahList.add(new NilaiMataKuliah("CS302", "Basis Data II", "3", "A", "A", "A"));
        nilaiMataKuliahList.add(new NilaiMataKuliah("CS304", "Jaringan Komputer", "4", "A", "C", "B"));
        nilaiMataKuliahList.add(new NilaiMataKuliah("CS305", "Algoritma & Struktur Data", "2", "A", "B", "A-"));

        adapter.notifyDataSetChanged();
    }

    private void setupClickListeners() {
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        ivNotification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(KhsActivity.this, "Notifikasi", Toast.LENGTH_SHORT).show();
            }
        });

        btnCetakPdf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(KhsActivity.this, "Mencetak KHS & Simpan PDF", Toast.LENGTH_SHORT).show();
            }

        });
    }
}