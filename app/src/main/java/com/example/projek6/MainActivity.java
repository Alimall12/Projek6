package com.example.projek6;

import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editNomer;
    private Spinner dropKategori;
    private Spinner dropNegara;
    private Button konfirmasi;
    private String selectedKategori = "Pilih Kategori";
    private String selectedNegara = "+62";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // EdgeToEdge dihapus

        editNomer = findViewById(R.id.editNomer);
        dropKategori = findViewById(R.id.dropKategori);
        dropNegara = findViewById(R.id.dropNegara);
        konfirmasi = findViewById(R.id.konfirm);

        setupNegaraSpinner();
        setupKategoriSpinner();

        konfirmasi.setOnClickListener(v -> konfirmasi());
    }

    private void setupNegaraSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.negara, android.R.layout.simple_spinner_item);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        dropNegara.setAdapter(adapter);

        dropNegara.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                selectedNegara = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupKategoriSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.kategori, android.R.layout.simple_spinner_item);

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        dropKategori.setAdapter(adapter);

        dropKategori.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                selectedKategori = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    public void konfirmasi() {
        String nomor = editNomer.getText().toString().trim();

        if (nomor.isEmpty()) {
            showValidationDialog("Silakan masukkan nomor telepon");
            return;
        }

        if (selectedKategori.equals("Pilih Kategori")) {
            showValidationDialog("Silakan pilih kategori nomor");
            return;
        }

        if (nomor.startsWith("0")) nomor = nomor.substring(1);

        String fullNumber = selectedNegara + " " + nomor;

        String message = "Nomor Anda:\n" + fullNumber + "\nKategori: " + selectedKategori;

        showResultDialog(message, fullNumber, selectedKategori);
    }

    private void showValidationDialog(String msg) {
        new AlertDialog.Builder(this)
                .setTitle("Data Tidak Valid")
                .setMessage(msg)
                .setCancelable(false)
                .setPositiveButton("OK", (dialog, which) -> editNomer.requestFocus())
                .show();
    }

    private void showResultDialog(String message, String fullNumber, String selectedKategori) {
        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi Data")
                .setMessage(message)
                .setCancelable(false)
                .setPositiveButton("Simpan", (dialog, which) -> {
                    savePhoneData(fullNumber, selectedKategori);
                    Toast.makeText(this, "Data telah disimpan", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Batal", (dialog, which) -> dialog.dismiss())
                .show();

    }

    private void savePhoneData(String phoneNumber, String category) {
        System.out.println("Data Disimpan:");
        System.out.println("Nomor: " + phoneNumber);
        System.out.println("Kategori: " + category);
    }
}
