package com.example.relative2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class InfoActivity extends AppCompatActivity {

    private TextView jadwalSeninTextView, jadwalSelasaTextView, infoDetailTextView;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_info);


        jadwalSeninTextView = findViewById(R.id.jadwal_senin);
        jadwalSelasaTextView = findViewById(R.id.jadwal_selasa);
        infoDetailTextView = findViewById(R.id.info_detail);
        btnBack = findViewById(R.id.btnBack);


        setInfoData();


        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(InfoActivity.this, MainActivity.class);

            startActivity(intent);
            finish();
        });
    }

    private void setInfoData() {

        jadwalSeninTextView.setText("Senin:\n07:00 - Matematika Diskrit\n09:00 - Konsep Jaringan Komputer");
        jadwalSelasaTextView.setText("Selasa:\n07:00 - Pemograman Mobile\n13:00 - Kualitas Perangkat Lunak");

        infoDetailTextView.setText(
                "Mata Kuliah: Pemrograman Mobile\n" +
                        "Dosen: Prawidya Destarianto\n" +
                        "📌 Fokus pada praktik pengembangan aplikasi Android menggunakan Java/Kotlin.\n" +
                        "👉 Output: Mahasiswa berhasil membuat aplikasi mobile sederhana siap pakai."


        );
    }
}
