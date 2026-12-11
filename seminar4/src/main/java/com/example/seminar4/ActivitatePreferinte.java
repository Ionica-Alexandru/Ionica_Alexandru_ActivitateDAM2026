package com.example.seminar4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.Group;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class ActivitatePreferinte extends AppCompatActivity {

    String[] culorile = {"#FFFFFF", "#FFF9C4", "#BBDEFB", "#C8E6C9", "#F8BBD0", "#E1BEE7"};
    ViewGroup mainLayoutGroup;

    public static ArrayAdapter<String> adaptorSpinner(Context ctx, String[] elemente)
    {
        SharedPreferences sp=ctx.getSharedPreferences("Preferences",MODE_PRIVATE);
        String font=sp.getString("font","sans-serif");
        Typeface typeface=Typeface.create(font,Typeface.NORMAL);

        ArrayAdapter<String> adapter=new ArrayAdapter<String>(ctx, android.R.layout.simple_list_item_1, elemente){
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                TextView tv= (TextView) super.getView(position, convertView, parent);
                tv.setTypeface(typeface);
                return tv;
            }

            @Override
            public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                TextView tv= (TextView) super.getDropDownView(position, convertView, parent);
                tv.setTypeface(typeface);
                return tv;
            }
        };
        return adapter;
    }

    public static void citestePref(Activity activitate)
    {
        SharedPreferences sp=activitate.getSharedPreferences("Preferences",MODE_PRIVATE);
        String c=sp.getString("culoare","#FFFFFF");
        String f=sp.getString("font","sans-serif");

        ViewGroup layout = activitate.findViewById(R.id.main);
        layout.setBackgroundColor(Color.parseColor(c));
        aplicaRecursiv(layout, Typeface.create(f, Typeface.NORMAL));
    }

    public static void aplicaRecursiv(View view, Typeface typeface)
    {
        if(view instanceof TextView)
        {
            TextView tv= (TextView) view;
            tv.setTypeface(typeface);
        }
        if(view instanceof Spinner)
        {
            Spinner spinner = (Spinner) view;
            int pozitieSelectata = spinner.getSelectedItemPosition();
            String[] elemente = new String[spinner.getCount()];
            for (int i = 0; i < spinner.getCount(); i++) {
                elemente[i] = spinner.getItemAtPosition(i).toString();
            }
            spinner.setAdapter(adaptorSpinner(view.getContext(), elemente));
            spinner.setSelection(pozitieSelectata);
        }
        if(view instanceof ViewGroup)
        {
            ViewGroup viewGroup= (ViewGroup) view;
            for(int i=0;i<viewGroup.getChildCount();i++)
                aplicaRecursiv(viewGroup.getChildAt(i),typeface);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_preferinte);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        citestePref(ActivitatePreferinte.this);
        Spinner s_font = findViewById(R.id.spinnerFont);
        Spinner s_culoare = findViewById(R.id.spinnerCuloare);

        SharedPreferences sp=this.getSharedPreferences("Preferences",MODE_PRIVATE);
        String c=sp.getString("culoare","#FFFFFF");
        String f=sp.getString("font","sans-serif");

        for(int i=0;i<culorile.length;i++)
        {
            if(culorile[i].equals(c))
                s_culoare.setSelection(i);
        }
        for(int i=0;i<s_font.getCount();i++)
        {
            if(s_font.getItemAtPosition(i).equals(f))
                s_font.setSelection(i);
        }

        mainLayoutGroup = findViewById(R.id.main);

        Button buton = findViewById(R.id.buttonSalveazaPref);
        buton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String font = s_font.getSelectedItem().toString();
                int poz_c = s_culoare.getSelectedItemPosition();
                String culoare = culorile[poz_c];

                SharedPreferences sp=getSharedPreferences("Preferences",MODE_PRIVATE);
                SharedPreferences.Editor editor=sp.edit();

                editor.putString("font",font);
                editor.putString("culoare",culoare);

                editor.commit();
                citestePref(ActivitatePreferinte.this);
            }
        });

        Button inapoi=findViewById(R.id.buttonInapoiPref);
        inapoi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(ActivitatePreferinte.this, ActivitatePrimara.class);
                startActivity(intent);
                finish();
            }
        });

    }
}