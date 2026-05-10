package com.example.siakad;


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class InfoPembayaranActivity extends AppCompatActivity {

    Button btnBayar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info_pembayaran);

        btnBayar = findViewById(R.id.btnBayar);

        btnBayar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(
                        InfoPembayaranActivity.this,
                        "Menu pembayaran akan dibuka",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}
