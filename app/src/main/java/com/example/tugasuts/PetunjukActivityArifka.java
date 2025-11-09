package com.example.tugasuts; // Pastikan ini sesuai dengan package Anda

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PetunjukActivityArifka extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Menghubungkan Activity ini dengan layout XML Petunjuk Penggunaan
        setContentView(R.layout.activity_petunjuk_arifka);

        // 1. Inisialisasi TextView dan menampilkan konten Petunjuk
        TextView tvPetunjuk = findViewById(R.id.tvPetunjukContentArif);
        tvPetunjuk.setText(
                "1. Jalankan Aplikasi\n\n" +
                        "2. Pilih Icon Gaji Pegawai untuk menjalankan simulasi\n\n" +
                        "3. Pilih petunjuk penggunaan untuk cara penggunaan\n\n" +
                        "4. Pilih Tentang Aplikasi untuk informasi tentang aplikasi\n\n" +
                        "5. Pilih Exit untuk keluar aplikasi"
        ); // Konten Petunjuk dari soal

        // 2. Inisialisasi dan Logika Tombol Kembali
        Button btnKembali = findViewById(R.id.btnKembaliPetunjukArif);
        btnKembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Perintah untuk kembali ke Activity sebelumnya (Menu Utama)
                finish();
            }
        });
    }
}