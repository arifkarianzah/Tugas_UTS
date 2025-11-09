package com.example.tugasuts;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.tabs.TabLayout;

// Import untuk Grafik
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import android.graphics.Color;
import java.util.ArrayList;

public class ArusKasActivityArifka extends AppCompatActivity {

    private LineChart chartArifka;
    private TabLayout tabLayout;

    // Nama bulan untuk Sumbu X
    private final String[] months = new String[]{"Des", "Jan", "Feb", "Mar", "Apr", "Mei", "Jun", "Jul", "Agu", "Sep", "Okt", "Nov"};

    // Definisi Warna Profesional dan Serasi
    private static final int COLOR_INCOME = Color.parseColor("#4CAF50"); // Hijau untuk Pendapatan
    private static final int COLOR_EXPENSE = Color.parseColor("#E53935"); // Merah untuk Pengeluaran
    private static final int COLOR_GRID = Color.parseColor("#E0E0E0"); // Abu-abu terang untuk garis grid
    private static final int COLOR_TEXT = Color.parseColor("#616161"); // Abu-abu gelap untuk teks

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aruskas_arifka);

        // --- 1. Inisialisasi Komponen ---
        tabLayout = findViewById(R.id.tabLayoutArifka);
        chartArifka = findViewById(R.id.lineChartArifka);
        Button btnKembali = findViewById(R.id.btnKembaliArusKasArifka);

        // --- 2. Setup Tampilan Awal ---
        tabLayout.addTab(tabLayout.newTab().setText("Tahunan"));
        tabLayout.addTab(tabLayout.newTab().setText("Bulanan"));
        tabLayout.addTab(tabLayout.newTab().setText("Tanggal"));
        tabLayout.selectTab(tabLayout.getTabAt(0)); // Pilih Tahunan

        setupChart();
        loadChartData(); // Muat data awal

        // --- 3. Logika Interaksi ---
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                // Saat Tab diklik, data grafik akan dimuat ulang
                loadChartData();
                Toast.makeText(ArusKasActivityArifka.this, "Filter " + tab.getText() + " dipilih", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        // Logika Tombol Kembali
        btnKembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void setupChart() {
        // Pengaturan Tampilan Umum yang Bersih
        chartArifka.getDescription().setEnabled(false);
        chartArifka.getLegend().setEnabled(false);
        chartArifka.setTouchEnabled(false);
        chartArifka.setDrawGridBackground(false);

        // --- Sumbu X (Bulan) ---
        XAxis xAxis = chartArifka.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setValueFormatter(new IndexAxisValueFormatter(months));
        xAxis.setGranularity(1f);
        xAxis.setDrawGridLines(false);
        xAxis.setLabelCount(12, false);
        xAxis.setAxisLineColor(COLOR_GRID);
        xAxis.setTextColor(COLOR_TEXT);
        xAxis.setTextSize(10f);

        // --- Sumbu Y Kiri (Nilai) ---
        YAxis leftAxis = chartArifka.getAxisLeft();
        leftAxis.setAxisMinimum(0f);
        leftAxis.setAxisMaximum(5500000f);
        leftAxis.setLabelCount(6, true);
        leftAxis.setDrawAxisLine(false);
        leftAxis.setGridColor(COLOR_GRID);
        leftAxis.setTextColor(COLOR_TEXT);
        leftAxis.setTextSize(10f);

        // Formatter untuk Rupiah (Pemformatan Keren)
        leftAxis.setValueFormatter(new IndexAxisValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                if (value == 0) return "0";
                return String.format("%,.0f", value).replace(',', '.');
            }
        });

        // --- Sumbu Y Kanan (Dihilangkan) ---
        chartArifka.getAxisRight().setEnabled(false);

        // Animasi halus
        chartArifka.animateY(1200);
    }

    private void loadChartData() {
        // Data Pendapatan (Hijau)
        ArrayList<Entry> entriesIncome = new ArrayList<>();
        entriesIncome.add(new Entry(0, 50000f));
        entriesIncome.add(new Entry(1, 150000f));
        entriesIncome.add(new Entry(2, 300000f));
        entriesIncome.add(new Entry(3, 4500000f));
        entriesIncome.add(new Entry(4, 50000f));
        entriesIncome.add(new Entry(5, 50000f));
        entriesIncome.add(new Entry(6, 100000f));
        entriesIncome.add(new Entry(7, 300000f));
        entriesIncome.add(new Entry(8, 5000000f));
        entriesIncome.add(new Entry(9, 200000f));
        entriesIncome.add(new Entry(10, 50000f));
        entriesIncome.add(new Entry(11, 100000f));

        // Data Pengeluaran (Merah)
        ArrayList<Entry> entriesExpense = new ArrayList<>();
        entriesExpense.add(new Entry(0, 200000f));
        entriesExpense.add(new Entry(1, 80000f));
        entriesExpense.add(new Entry(2, 400000f));
        entriesExpense.add(new Entry(3, 4000000f));
        entriesExpense.add(new Entry(4, 100000f));
        entriesExpense.add(new Entry(5, 120000f));
        entriesExpense.add(new Entry(6, 50000f));
        entriesExpense.add(new Entry(7, 400000f));
        entriesExpense.add(new Entry(8, 4500000f));
        entriesExpense.add(new Entry(9, 100000f));
        entriesExpense.add(new Entry(10, 4200000f));
        entriesExpense.add(new Entry(11, 50000f));

        // 1. LineDataSet untuk Pendapatan
        LineDataSet setIncome = new LineDataSet(entriesIncome, "Pendapatan");
        setIncome.setColor(COLOR_INCOME);
        setIncome.setFillColor(Color.parseColor("#664CAF50")); // Transparansi 66 (sekitar 40%)
        setIncome.setDrawFilled(true);
        setIncome.setDrawCircles(false);
        setIncome.setLineWidth(3f);
        setIncome.setMode(LineDataSet.Mode.CUBIC_BEZIER);
        setIncome.setDrawValues(false);

        // 2. LineDataSet untuk Pengeluaran
        LineDataSet setExpense = new LineDataSet(entriesExpense, "Pengeluaran");
        setExpense.setColor(COLOR_EXPENSE);
        setExpense.setFillColor(Color.parseColor("#66FFCDD2")); // Transparansi 66
        setExpense.setDrawFilled(true);
        setExpense.setDrawCircles(false);
        setExpense.setLineWidth(3f);
        setExpense.setMode(LineDataSet.Mode.CUBIC_BEZIER);
        setExpense.setDrawValues(false);

        // 3. Gabungkan Data
        LineData data = new LineData(setIncome, setExpense);

        // 4. Set Data dan Refresh Chart
        chartArifka.setData(data);
        chartArifka.invalidate();
    }
}