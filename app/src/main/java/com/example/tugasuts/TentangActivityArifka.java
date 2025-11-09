package com.example.tugasuts; // Sesuaikan dengan package Anda

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TentangActivityArifka extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Menghubungkan Activity ini dengan layout XML Tentang Aplikasi
        setContentView(R.layout.activity_tentang_arifka);

        // 1. Inisialisasi TextView untuk konten utama
        TextView tvContentTentang = findViewById(R.id.tvContentTentangArif);
        TextView tvKampus = findViewById(R.id.tvKampusArif);
        TextView tvKontak = findViewById(R.id.tvKontakArif);

        // Menampilkan informasi aplikasi (sesuai dokumen soal)
        tvContentTentang.setText(
                "Sallary Counting Versi 1.0\n\n" +
                        "By: UAS Universitas Hang Tuah Pekanabaru\n" +
                        "Email: herianto.sy@gmail.com"
        );

        // Menampilkan informasi kampus (sesuai dokumen soal) [cite: 9]
        tvKampus.setText(
                "YAYASAN HANG TUAH PEKANBARU\n" +
                        "UNIVERSITAS HANG TUAH PEKANBARU"
        );

        // Menampilkan kontak kampus (sesuai dokumen soal) [cite: 9]
        tvKontak.setText(
                "Jl. Mustafa Sari Pekanbaru Riau. Telp. 0761 33815 Fax. 0761 863646.\n" +
                        "Website : http://stmikhtp.ac.id"
        );

        // 2. Inisialisasi dan Logika Tombol Kembali
        Button btnKembali = findViewById(R.id.btnKembaliTentangArif);
        btnKembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Perintah untuk kembali ke Activity sebelumnya (Menu Utama)
                finish();
            }
        });
    }
}