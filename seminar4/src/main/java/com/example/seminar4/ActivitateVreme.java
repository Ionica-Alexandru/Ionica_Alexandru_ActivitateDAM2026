package com.example.seminar4;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ActivitateVreme extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_vreme);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ActivitatePreferinte.citestePref(ActivitateVreme.this);

        EditText cautaOras = findViewById(R.id.cautaOras);
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        Button buton = findViewById(R.id.button4);

        buton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String oras = cautaOras.getText().toString().trim().replace(" ", "%20");
                if (oras.isEmpty()) {
                    return;
                }

                executor.execute(new Runnable() {
                    @Override
                    public void run() {
                        String link = "https://dataservice.accuweather.com/locations/v1/cities/search?q=" + oras;

                        Spinner spinner=findViewById(R.id.spinnerVreme);
                        String perioada;
                        if(spinner.getSelectedItem().toString().equals("1 zi"))
                            perioada="1day";
                        else if(spinner.getSelectedItem().toString().equals("5 zile"))
                            perioada="5day";
                        else
                            return;
                        String link2="https://dataservice.accuweather.com/forecasts/v1/daily/"+perioada+"/";
                        try {
                            URL url = new URL(link);
                            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                            conn.setRequestMethod("GET");
                            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));

                            StringBuilder builder = new StringBuilder();
                            String linie;
                            while ((linie = reader.readLine()) != null) {
                                builder.append(linie);
                            }
                            JSONArray vector = new JSONArray(builder.toString());
                            if (vector.length() > 0) {
                                JSONObject obiect = vector.getJSONObject(0);
                                String cheieOras = obiect.getString("Key");

                                link2+=cheieOras;
                                link2+="?metric=true";
                                URL url2 = new URL(link2);
                                HttpURLConnection conn2 = (HttpURLConnection) url2.openConnection();
                                conn2.setRequestMethod("GET");

                                BufferedReader reader2 = new BufferedReader(new InputStreamReader(conn2.getInputStream()));

                                StringBuilder builder2 = new StringBuilder();
                                String linie2;
                                while ((linie2 = reader2.readLine()) != null) {
                                    builder2.append(linie2);
                                }
                                JSONObject obiect2 = new JSONObject(builder2.toString());
                                StringBuilder vreme=new StringBuilder();

                                JSONObject obiect2_1=new JSONObject(obiect2.getString("Headline"));
                                String descriere=obiect2_1.getString("Text")+"\n\n";
                                vreme.append(descriere);

                                JSONArray vector2_1=new JSONArray(obiect2.getString("DailyForecasts"));

                                int n=1;
                                if(spinner.getSelectedItem().toString().equals("5 zile"))
                                    n=5;

                                for(int i=0;i<n;i++) {
                                    vreme.append("\n");
                                    String ziua="Ziua "+(i+1)+"\n";
                                    vreme.append(ziua);
                                    JSONObject obiect2_v1 = vector2_1.getJSONObject(i);
                                    JSONObject obiect2_v1_1 = obiect2_v1.getJSONObject("Temperature");

                                    JSONObject obiect2_v1_1_min = obiect2_v1_1.getJSONObject("Minimum");
                                    String minn = obiect2_v1_1_min.getString("Value");
                                    String MINN = "Temperatura minima: " + minn + " grade Celsius" + "\n";
                                    vreme.append(MINN);

                                    JSONObject obiect2_v2_1_max = obiect2_v1_1.getJSONObject("Maximum");
                                    String maxx = obiect2_v2_1_max.getString("Value");
                                    String MAXX = "Temperatura maxima: " + maxx + " grade Celsius" + "\n";
                                    vreme.append(MAXX);
                                }
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        TextView tv = findViewById(R.id.textView7);
                                        tv.setText(cheieOras);

                                        TextView tv2=findViewById(R.id.textViewVreme);
                                        tv2.setText(vreme);
                                        if(spinner.getSelectedItem().toString().equals("5 zile")) {
                                            tv2.setTranslationY(200f);
                                            tv2.setTextSize(16);
                                        }
                                    }
                                });
                            } else {
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        Toast.makeText(ActivitateVreme.this, "Oras negasit", Toast.LENGTH_SHORT).show();
                                    }
                                });
                            }
                        } catch (MalformedURLException e) {
                            throw new RuntimeException(e);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                    }
                });
            }
        });
    }
}