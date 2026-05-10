package com.example.siakad;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;


import java.time.LocalDate;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvNamaMahasiswa, tvNpm, tvProdi, tvSemester;
    private CardView cardKrs, cardKhs, cardAbsensi, cardPembayaran, cardInfo, cardJadwal, cardProfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        initViews();
        setMahasiswaData();
        setMenuClickListeners();

        // 🔒 Notifikasi hanya muncul SEKALI setelah login
        showWelcomeNotificationOnce();

    }

    private void initViews() {
        tvNamaMahasiswa = findViewById(R.id.tvNamaMahasiswa);
        tvNpm = findViewById(R.id.tvNpm);
        tvProdi = findViewById(R.id.tvProdi);
        tvSemester = findViewById(R.id.tvSemester);

        cardKrs = findViewById(R.id.cardKrs);
        cardKhs = findViewById(R.id.cardKhs);
        cardAbsensi = findViewById(R.id.cardAbsensi);
        cardPembayaran = findViewById(R.id.cardPembayaran);
        cardInfo = findViewById(R.id.cardInfo);
        cardJadwal = findViewById(R.id.cardJadwal);
        cardProfil = findViewById(R.id.cardProfil);
    }

    private void setMahasiswaData() {
        tvNamaMahasiswa.setText("NITA AYU TIARA");
        tvNpm.setText("NPM 230203002");
        tvProdi.setText("REKAYASA PERANGKAT LUNAK");
        tvSemester.setText("Semester 5");
    }

    private void setMenuClickListeners() {

        cardKrs.setOnClickListener(v -> {
            showNotification(
                    "KRS Dibuka",
                    "Periode pengisian KRS Semester 5 telah dibuka"
            );
            startActivity(new Intent(this, KrsActivity.class));
        });

        cardKhs.setOnClickListener(v ->
                startActivity(new Intent(this, KhsActivity.class))
        );

        cardAbsensi.setOnClickListener(v ->
                startActivity(new Intent(this, AbsensiActivity.class))
        );

        cardPembayaran.setOnClickListener(v ->
                startActivity(new Intent(this, InfoPembayaranActivity.class))
        );

        cardInfo.setOnClickListener(v ->
                startActivity(new Intent(this, InformasiAkademikActivity.class))
        );

        cardJadwal.setOnClickListener(v ->
                startActivity(new Intent(this, JadwalKuliahActivity.class))
        );

        // 🔑 PROFIL HANYA TERBUKA SAAT DIKLIK
        cardProfil.setOnClickListener(v ->
                startActivity(new Intent(this, ProfilActivity.class))
        );
    }

    // =========================
    // NOTIFIKASI UMUM
    // =========================
    private void showNotification(String title, String message) {

        String channelId = "siakad_channel";

        NotificationManager manager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    channelId,
                    "SIAKAD Notification",
                    NotificationManager.IMPORTANCE_HIGH
            );
            manager.createNotificationChannel(channel);
        }

        // 🔒 PendingIntent AMAN
        Intent intent = new Intent(this, DashboardActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

        PendingIntent pendingIntent = PendingIntent.getActivity(
                this,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(this, channelId)
                        .setSmallIcon(R.drawable.ic_notifikasi2)
                        .setContentTitle(title)
                        .setContentText(message)
                        .setAutoCancel(true)
                        .setContentIntent(pendingIntent);

        manager.notify((int) System.currentTimeMillis(), builder.build());
    }

    // =========================
    // NOTIFIKASI SELAMAT DATANG (1X SAJA)
    // =========================
    private void showWelcomeNotificationOnce() {
        SharedPreferences prefs = getSharedPreferences("siakad_prefs", MODE_PRIVATE);
        boolean shown = prefs.getBoolean("welcome_shown", false);

        if (!shown) {
            showNotification(
                    "SIAKAD",
                    "Selamat datang di Sistem Informasi Akademik"
            );
            prefs.edit().putBoolean("welcome_shown", true).apply();
        }
    }


}
