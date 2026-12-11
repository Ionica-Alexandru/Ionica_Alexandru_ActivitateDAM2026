package com.example.seminar4;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ActivitateTertiara3 extends AppCompatActivity {

    List<Sticla> sticle=new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_tertiara3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ActivitatePreferinte.citestePref(ActivitateTertiara3.this);
        ListView listV=findViewById(R.id.listView2);

        SharedPreferences sp = getSharedPreferences("sharedPref2", MODE_PRIVATE);
        int nr = sp.getInt("numar", 0);

        for (int i = 1; i <= nr; i++) {
            String brand = sp.getString("brand" + i, null);
            if (brand != null) {
                tip tipApa = tip.valueOf(sp.getString("tip" + i, "Plata"));
                int volum = sp.getInt("volum" + i, 500);
                float pret = sp.getFloat("pret" + i, 0f);
                String magStr = sp.getString("magazine" + i, "");
                List<String> magazine = new ArrayList<>();
                if (!magStr.isEmpty()) {
                    for (String m : magStr.split(", ")) {
                        magazine.add(m);
                    }
                }
                float nota = sp.getFloat("nota" + i, 0f);

                sticle.add(new Sticla(brand, tipApa, volum, pret, magazine, nota));
            }
        }

        ArrayAdapter<Sticla> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, sticle);
        listV.setAdapter(adapter);
    }
}