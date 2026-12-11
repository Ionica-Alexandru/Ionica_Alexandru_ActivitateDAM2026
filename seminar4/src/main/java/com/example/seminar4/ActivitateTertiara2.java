package com.example.seminar4;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.google.android.material.listitem.ListItemViewHolder;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ActivitateTertiara2 extends AppCompatActivity {

    SticlaDatabase database;
    List<SticlaBD> sticlaBDList=new ArrayList<>();
    int idModificat=0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_tertiara2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ActivitatePreferinte.citestePref(ActivitateTertiara2.this);
        database=Room.databaseBuilder(ActivitateTertiara2.this,SticlaDatabase.class,"SticlaDatabase").allowMainThreadQueries().build();
        ListView lv=findViewById(R.id.listViewBD);

        Button button1=findViewById(R.id.butonToateSticlele);
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<SticlaBD> sticlaBDList_loc=new ArrayList<>();
                sticlaBDList_loc=database.getSticlaDao().getAllSticle();
                ArrayAdapter<SticlaBD> adapter = new ArrayAdapter<>(ActivitateTertiara2.this, android.R.layout.simple_list_item_1, sticlaBDList_loc);
                lv.setAdapter(adapter);

                sticlaBDList=sticlaBDList_loc;
            }
        });

        Button button2=findViewById(R.id.butonSelecteazaDupaBrand);
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<SticlaBD> sticlaBDList_loc=new ArrayList<>();

                EditText et=findViewById(R.id.editTextBrandBD);
                String brand=et.getText().toString();

                sticlaBDList_loc=database.getSticlaDao().getSticleByBrand(brand);
                ArrayAdapter<SticlaBD> adapter=new ArrayAdapter<>(ActivitateTertiara2.this, android.R.layout.simple_list_item_1, sticlaBDList_loc);
                lv.setAdapter(adapter);

                sticlaBDList=sticlaBDList_loc;
            }
        });

        Button button3=findViewById(R.id.butonStergeTot);
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                database.getSticlaDao().deleteAll();

                List<SticlaBD> sticlaBDList_loc=new ArrayList<>();
                sticlaBDList_loc=database.getSticlaDao().getAllSticle();
                ArrayAdapter<SticlaBD> adapter = new ArrayAdapter<>(ActivitateTertiara2.this, android.R.layout.simple_list_item_1, sticlaBDList_loc);
                lv.setAdapter(adapter);

                sticlaBDList=sticlaBDList_loc;
            }
        });

        lv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                database.getSticlaDao().delete(sticlaBDList.get(position));

                sticlaBDList.remove(position);
                ArrayAdapter<SticlaBD> adapter=new ArrayAdapter<>(ActivitateTertiara2.this, android.R.layout.simple_list_item_1,sticlaBDList);
                lv.setAdapter(adapter);

                return false;
            }
        });

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent_modifica=new Intent(ActivitateTertiara2.this,ActivitateDatabase.class);
                intent_modifica.putExtra("sticla_key", sticlaBDList.get(position));
                idModificat=position;
                startActivityForResult(intent_modifica,209);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode==209)
            if(resultCode==RESULT_OK)
            {
                sticlaBDList=database.getSticlaDao().getAllSticle();
                ListView lv=findViewById(R.id.listViewBD);
                ArrayAdapter<SticlaBD> adapter=new ArrayAdapter<>(ActivitateTertiara2.this, android.R.layout.simple_list_item_1,sticlaBDList);
                lv.setAdapter(adapter);
            }
    }
}