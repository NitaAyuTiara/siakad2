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

public class KrsActivity extends AppCompatActivity {

    private ImageView ivBack, ivNotification;
    private RecyclerView rvMataKuliah;
    private MaterialButton btnCetakPdf;
    private MataKuliahAdapter adapter;
    private List<MatakuliahActivity> mataKuliahList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_krs);

        initViews();
        setupRecyclerView();
        loadMataKuliahData();
        setupClickListeners();
    }

    private void initViews() {
        ivBack = findViewById(R.id.ivBack);
        ivNotification = findViewById(R.id.ivNotification);
        rvMataKuliah = findViewById(R.id.rvMataKuliah);
        btnCetakPdf = findViewById(R.id.btnCetakPdf);
    }

    private void setupRecyclerView() {
        mataKuliahList = new ArrayList<>();
        adapter = new MataKuliahAdapter(this, mataKuliahList);
        rvMataKuliah.setLayoutManager(new LinearLayoutManager(this));
        rvMataKuliah.setAdapter(adapter);
    }

    private void loadMataKuliahData() {
        mataKuliahList.add(new MatakuliahActivity("CS301", "Pemrograman Web Lanjut", "3 SKS", "A", "Sen, 08:00 - 10:30", "Dr. Budi Santoso, M.Kom."));
        mataKuliahList.add(new MatakuliahActivity("CS302", "Basis Data II", "3 SKS", "B", "Rab, 13:00 - 15:30", "Prof. Siti Aminah, M.Sc."));
        mataKuliahList.add(new MatakuliahActivity("CS303", "Jaringan Komputer", "3 SKS", "A", "Kam, 10:00 - 12:30", "Ir. Joko Widodo, M.T."));
        mataKuliahList.add(new MatakuliahActivity("CS304", "Algoritma & Struktur Data", "4 SKS", "C", "Jum, 08:00 - 11:30", "Dr. Rina Suryani, M.Eng."));
        mataKuliahList.add(new MatakuliahActivity("CS305", "Etika Profesi", "2 SKS", "A", "Sel, 14:00 - 16:00", "Asep Saepul, S.H., M.H."));

        adapter.notifyDataSetChanged();
    }

    private void setupClickListeners() {

        if (ivBack != null) {
            ivBack.setOnClickListener(v -> finish());
        }

        if (ivNotification != null) {
            ivNotification.setOnClickListener(v ->
                    Toast.makeText(KrsActivity.this, "Notifikasi", Toast.LENGTH_SHORT).show()
            );
        }

        btnCetakPdf.setOnClickListener(v ->
                Toast.makeText(KrsActivity.this, "Mencetak KRS & Simpan PDF", Toast.LENGTH_SHORT).show()
        );
    }
}
