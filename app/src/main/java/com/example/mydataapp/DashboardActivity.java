package com.example.mydataapp;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    private ArrayList<String> dataList = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        EditText etNim = findViewById(R.id.etNim);
        EditText etNama = findViewById(R.id.etNama);
        EditText etProdi = findViewById(R.id.etProdi);
        EditText etKelas = findViewById(R.id.etKelas);
        EditText etAlamat = findViewById(R.id.etAlamat);
        EditText etEmail = findViewById(R.id.etEmail);
        Button btnTambah = findViewById(R.id.btnTambah);
        ListView listViewData = findViewById(R.id.listViewData);
        Button btnLogout = findViewById(R.id.btnLogout);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dataList);
        listViewData.setAdapter(adapter);

        btnTambah.setOnClickListener(v -> {
            String nim = etNim.getText().toString();
            String nama = etNama.getText().toString();
            String prodi = etProdi.getText().toString();
            String kelas = etKelas.getText().toString();
            String alamat = etAlamat.getText().toString();
            String email = etEmail.getText().toString();

            if (!nim.trim().isEmpty() && !nama.trim().isEmpty()) {
                String gabunganData = "NIM: " + nim + "\nNama: " + nama + "\nProdi: " + prodi + " | Kelas: " + kelas + "\nEmail: " + email + "\nAlamat: " + alamat;

                dataList.add(gabunganData);
                adapter.notifyDataSetChanged();

                etNim.getText().clear();
                etNama.getText().clear();
                etProdi.getText().clear();
                etKelas.getText().clear();
                etAlamat.getText().clear();
                etEmail.getText().clear();

                Toast.makeText(DashboardActivity.this, "Data Berhasil Ditambahkan!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(DashboardActivity.this, "NIM dan Nama wajib diisi!", Toast.LENGTH_SHORT).show();
            }
        });

        btnLogout.setOnClickListener(v -> {
            SharedPreferences sharedPreferences = getSharedPreferences("MyDataAppSession", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();

            editor.clear();
            editor.apply();

            Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}