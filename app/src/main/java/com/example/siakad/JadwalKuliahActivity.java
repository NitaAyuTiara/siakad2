package com.example.siakad;

import android.os.Bundle;
import android.widget.CalendarView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class JadwalKuliahActivity extends AppCompatActivity {

    CalendarView calendarView;
    TextView tvTanggal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jadwal_kuliah);

        calendarView = findViewById(R.id.calendarView);
        tvTanggal = findViewById(R.id.tvTanggal);

        calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            String tanggal = dayOfMonth + " / " + (month + 1) + " / " + year;
            tvTanggal.setText("Tanggal dipilih: " + tanggal);
        });
    }
}

