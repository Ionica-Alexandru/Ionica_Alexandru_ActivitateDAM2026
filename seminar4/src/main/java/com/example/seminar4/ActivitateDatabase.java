package com.example.seminar4;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ActivitateDatabase extends AppCompatActivity {

    private SticlaBD sticlaExistenta = null;

    private static SticlaDatabase database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_database);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ActivitatePreferinte.citestePref(ActivitateDatabase.this);
        database=Room.databaseBuilder(this,SticlaDatabase.class,"SticlaDatabase").allowMainThreadQueries().build();

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        EditText txtBrand = findViewById(R.id.brand_ET);
        Spinner spinner = findViewById(R.id.tip_s);
        RadioGroup radioGroup = findViewById(R.id.rb_group);
        EditText txtPret = findViewById(R.id.pret_ET);
        EditText txtID=findViewById(R.id.txtIDul);
        RatingBar ratingBar = findViewById(R.id.nota_rb);

        Intent intent1 = getIntent();
        if(intent1.hasExtra("sticla_key"))
        {
            sticlaExistenta= (SticlaBD) intent1.getSerializableExtra("sticla_key");
            txtBrand.setText(sticlaExistenta.brand);
            for(int i=0;i<spinner.getCount();i++)
                if(spinner.getItemAtPosition(i).toString().equals(sticlaExistenta.tip_apa))
                {
                    spinner.setSelection(i);
                    break;
                }
            String V="";
            if(sticlaExistenta.volum>=2000)
                V=sticlaExistenta.volum/1000+"l";
            else
                V=sticlaExistenta.volum+"ml";
            for (int i = 0; i < radioGroup.getChildCount(); i++) {
                RadioButton rb = (RadioButton) radioGroup.getChildAt(i);
                if(rb.getText().toString().equals(V))
                    rb.setChecked(true);
            }
            txtID.setText(String.valueOf(sticlaExistenta.id));
            txtID.setEnabled(false);
            txtPret.setText(String.valueOf(sticlaExistenta.pret));
            ratingBar.setRating(sticlaExistenta.nota);
        }

        Button buton = findViewById(R.id.button_adauga);
        buton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String brandu = txtBrand.getText().toString();
                String tipulApei = spinner.getSelectedItem().toString();

                int volumul = 0;
                int id_rb = radioGroup.getCheckedRadioButtonId();
                if (id_rb == R.id.mili_300)
                    volumul = 330;
                else if (id_rb == R.id.mili_500)
                    volumul = 500;
                else if (id_rb == R.id.litri_1)
                    volumul = 1000;
                else if (id_rb == R.id.litri_2)
                    volumul = 2000;

                double pretu = 0;
                try {
                    pretu = Double.parseDouble(txtPret.getText().toString());
                } catch (Exception ex) {
                    Toast.makeText(ActivitateDatabase.this, "Introdu un pret valid!", Toast.LENGTH_SHORT).show();
                }

                int id=0;
                try{
                    id = Integer.parseInt(txtID.getText().toString());
                }
                catch (Exception ex)
                {
                    Toast.makeText(ActivitateDatabase.this, "Introdu un id valid!", Toast.LENGTH_SHORT).show();
                }

                float notaM = ratingBar.getRating();

                SticlaBD sticla = new SticlaBD(id, brandu, tipulApei, volumul, (float) pretu, notaM);
                if(getIntent().hasExtra("sticla_key"))
                {
                    Intent intentResult=new Intent();
                    database.getSticlaDao().update(sticla);
                    intentResult.putExtra("sticla_key",sticla);
                    setResult(RESULT_OK,intentResult);
                    finish();
                }
                else{
                    database.getSticlaDao().insertSticla(sticla);

                    Intent intent2 = new Intent(ActivitateDatabase.this, ActivitatePrimara.class);
                    startActivity(intent2);
                }
            }
        });

        Switch switchul = findViewById(R.id.switch1);
        switchul.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                Double pretu;
                try {
                    pretu = Double.parseDouble(txtPret.getText().toString().trim());
                    if (isChecked) {
                        pretu = pretu + 0.5;
                    } else {
                        pretu = pretu - 0.5;
                    }
                    txtPret.setText(pretu.toString());
                } catch (NumberFormatException ex) {
                    Toast.makeText(ActivitateDatabase.this, "Introdu un pret valid!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}