package com.example.siakad;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AbsensiActivity extends AppCompatActivity {

    Spinner spMataKuliah;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_absensi);

        spMataKuliah = findViewById(R.id.spMataKuliah);
        btnSubmit = findViewById(R.id.btnSubmit);

        String[] mataKuliah = {
                "Pemrograman Web",
                "Pemrograman Mobile",
                "Basis Data",
                "Sistem Informasi"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                mataKuliah
        );

        spMataKuliah.setAdapter(adapter);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String mk = spMataKuliah.getSelectedItem().toString();
                Toast.makeText(
                        AbsensiActivity.this,
                        "Absensi untuk " + mk + " berhasil disimpan",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}
