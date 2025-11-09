package com.example.tugasuts;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import android.view.MenuItem;
import androidx.annotation.NonNull;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // =========================================================
        // A. LOGIKA MENU CARDVIEW (Menu Utama UTS)
        // =========================================================

        CardView cardGaji = findViewById(R.id.card_info_gaji_arifka);
        CardView cardPetunjuk = findViewById(R.id.card_petunjuk_arifka);
        CardView cardTentang = findViewById(R.id.card_tentang_arifka);
        CardView cardExit = findViewById(R.id.card_exit_arifka);

        // Navigasi CardView (Sudah Benar)
        cardGaji.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, GajiActivityArifka.class);
                startActivity(intent);
            }
        });
        // ... (Listener CardView lainnya tetap sama) ...
        cardPetunjuk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, PetunjukActivityArifka.class);
                startActivity(intent);
            }
        });
        cardTentang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, TentangActivityArifka.class);
                startActivity(intent);
            }
        });
        cardExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
            }
        });

        // =========================================================
        // B. LOGIKA BOTTOM NAVIGATION BAR (DIPERBAIKI)
        // =========================================================

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();

                if (itemId == R.id.nav_beranda) {
                    Toast.makeText(MainActivity.this, "Anda di Beranda", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (itemId == R.id.nav_arus_kas) {
                    // KOREKSI UTAMA: Ganti Toast menjadi Navigasi Intent
                    Intent intent = new Intent(MainActivity.this, ArusKasActivityArifka.class);
                    startActivity(intent);
                    return true;
                } else if (itemId == R.id.nav_profil) {
                    // Contoh untuk menu Profil (Anda bisa tambahkan Intent ke ProfilActivityArifka.class jika sudah dibuat)
                    Toast.makeText(MainActivity.this, "Menu Profil (Belum Diimplementasikan)", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (itemId == R.id.nav_keluar) {
                    finishAffinity();
                    return true;
                }
                return false;
            }
        });

        // Atur agar item Beranda default-nya terpilih saat pertama kali dibuka
        bottomNavigationView.setSelectedItemId(R.id.nav_beranda);
    }
}