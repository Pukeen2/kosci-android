package com.onaar.kosci_mkoe;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    int suma = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ArrayList<ImageView> kosci = new ArrayList<ImageView>();
        kosci.add(findViewById(R.id.kosc1));
        kosci.add(findViewById(R.id.kosc2));
        kosci.add(findViewById(R.id.kosc3));
        kosci.add(findViewById(R.id.kosc4));
        kosci.add(findViewById(R.id.kosc5));

        TextView wyniklosowania = findViewById(R.id.wyniklosowania);
        TextView wynikgry = findViewById(R.id.wynikgry);

        ArrayList<Drawable> zdjecia = new ArrayList<Drawable>();
        zdjecia.add(getDrawable(R.drawable.question));
        zdjecia.add(getDrawable(R.drawable.k1));
        zdjecia.add(getDrawable(R.drawable.k2));
        zdjecia.add(getDrawable(R.drawable.k3));
        zdjecia.add(getDrawable(R.drawable.k4));
        zdjecia.add(getDrawable(R.drawable.k5));
        zdjecia.add(getDrawable(R.drawable.k6));

        findViewById(R.id.rzut).setOnClickListener(view -> {
            ArrayList<Integer> wyniki = new ArrayList<Integer>();
            for (int i = 1; i <= 5; i++) {
                wyniki.add(losuj());
            }
            int k = 0;
            for (ImageView kosc: kosci) {
                kosc.setImageDrawable(zdjecia.get(wyniki.get(k)));
                k++;
            }
            String punktyrundy = "Wynik tego losowania: " + liczPunkty(wyniki);
            wyniklosowania.setText(punktyrundy);
            suma+=liczPunkty(wyniki);
            String punktygry = "Wynik gry: " + suma;
            wynikgry.setText(punktygry);
        });

        findViewById(R.id.reset).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int k = 0;
                for (ImageView kosc: kosci) {
                    kosc.setImageDrawable(zdjecia.get(0));
                    k++;
                }
                String punktyrundy = "Wynik tego losowania:";
                wyniklosowania.setText(punktyrundy);
                suma = 0;
                String punktygry = "Wynik gry: ";
                wynikgry.setText(punktygry);
            }
        });

    }

    public Integer losuj(){
        Random random = new Random();
        int losowana;
        losowana = random.nextInt(6)+1;
        return losowana;
    }

    public int liczPunkty(ArrayList<Integer> wyniki){
        int Punkty = 0;
        for(int i=1;i<=6;i++) {
            int LiczbaWystapien = 0;
            for (int kostka : wyniki) {
                if(kostka == i){
                    LiczbaWystapien++;
                    Punkty+=i;
                }
            }
            if(LiczbaWystapien==1){
                Punkty-=i;
            }
        }
        return Punkty;

    }
}