package com.example.tugasuts;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// Catatan: Pastikan class ini extends AppCompatActivity dan di-register di AndroidManifest.xml
public class GajiActivityArifka extends AppCompatActivity {

    // Deklarasi komponen input (EditText) dan output (TextView)
    private EditText etNikArif, etNamaArif, etGajiPokokArif, etTunjanganJabatanArif, etJumlahHariKerjaArif;
    private TextView tvTunjanganMakanArif, tvTunjanganTransportArif, tvGajiKotorArif, tvGajiBersihArif;
    private Button btnHitungArif;

    // Nilai Konstanta
    private static final double PAJAK_RATE = 0.10; // Pajak 10%
    private static final double UANG_MAKAN_PER_HARI = 10000; // Rp. 10.000
    private static final double UANG_TRANSPORT_PER_HARI = 5000; // Rp. 5.000

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Pastikan nama layout sesuai dengan yang telah dibuat (activity_gaji_arif.xml)
        setContentView(R.layout.activity_gaji_ariifka);

        // 1. Inisialisasi komponen (Binding View)
        initializeViews();

        // 2. Set listener untuk tombol Hitung
        btnHitungArif.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hitungGaji();
            }
        });
    }

    /**
     * Method untuk menginisialisasi semua komponen UI dari layout.
     */
    private void initializeViews() {
        // Input
        etNikArif = findViewById(R.id.etNikArif);
        etNamaArif = findViewById(R.id.etNamaArif);
        etGajiPokokArif = findViewById(R.id.etGajiPokokArif);
        etTunjanganJabatanArif = findViewById(R.id.etTunjanganJabatanArif);
        etJumlahHariKerjaArif = findViewById(R.id.etJumlahHariKerjaArif);

        // Output
        tvTunjanganMakanArif = findViewById(R.id.tvTunjanganMakanArif);
        tvTunjanganTransportArif = findViewById(R.id.tvTunjanganTransportArif);
        tvGajiKotorArif = findViewById(R.id.tvGajiKotorArif);
        tvGajiBersihArif = findViewById(R.id.tvGajiBersihArif);

        // Button
        btnHitungArif = findViewById(R.id.btnHitungArif);
    }

    /**
     * Method utama untuk mengambil input, melakukan perhitungan, dan menampilkan hasilnya.
     */
    private void hitungGaji() {
        // Validasi dan Pengambilan Input
        if (etGajiPokokArif.getText().toString().isEmpty() ||
                etTunjanganJabatanArif.getText().toString().isEmpty() ||
                etJumlahHariKerjaArif.getText().toString().isEmpty()) {
            Toast.makeText(this, "Mohon lengkapi semua input Gaji Pokok, Tunjangan Jabatan, dan Jumlah Hari Kerja.", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            double gajiPokok = Double.parseDouble(etGajiPokokArif.getText().toString());
            double tunjanganJabatan = Double.parseDouble(etTunjanganJabatanArif.getText().toString());
            int jumlahHariKerja = Integer.parseInt(etJumlahHariKerjaArif.getText().toString());

            // 1. Perhitungan Tunjangan Makan
            // Tunjangan makan didapat dari jumlah hari kerja dikali Rp. 10.000
            double tunjanganMakan = jumlahHariKerja * UANG_MAKAN_PER_HARI;

            // 2. Perhitungan Tunjangan Transportasi
            // Tunjangan transportasi didapat dari jumlah hari kerja dikali Rp. 5.000
            double tunjanganTransportasi = jumlahHariKerja * UANG_TRANSPORT_PER_HARI;

            // 3. Perhitungan Gaji Kotor
            // Gaji Kotor didapat dari gaji pokok ditambah tunjangan jabatan, tunjangan makan, tunjangan transportasi
            double gajiKotor = gajiPokok + tunjanganJabatan + tunjanganMakan + tunjanganTransportasi;

            // 4. Perhitungan Pajak
            // Pajak 10% dari gaji kotor dikurang pajak. (Asumsi: Pajak = 10% * Gaji Kotor)
            double pajak = gajiKotor * PAJAK_RATE;

            // 5. Perhitungan Gaji Bersih
            double gajiBersih = gajiKotor - pajak;

            // Menampilkan Hasil Output
            tvTunjanganMakanArif.setText("Tunjangan Makan: Rp. " + formatRupiah(tunjanganMakan));
            tvTunjanganTransportArif.setText("Tunjangan Transportasi: Rp. " + formatRupiah(tunjanganTransportasi));
            tvGajiKotorArif.setText("Gaji Kotor: Rp. " + formatRupiah(gajiKotor));
            tvGajiBersihArif.setText("Gaji Bersih: Rp. " + formatRupiah(gajiBersih));

            Toast.makeText(this, "Perhitungan Gaji Selesai!", Toast.LENGTH_SHORT).show();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Input Gaji, Tunjangan, atau Hari Kerja harus berupa angka yang valid.", Toast.LENGTH_LONG).show();
        }
    }

    /**
     * Helper method sederhana untuk memformat angka menjadi format Rupiah tanpa desimal.
     */
    private String formatRupiah(double number){
        return String.format("%,.0f", number).replace(',', '.');
    }
}
