package com.example.progectarkhypandroid;

import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.progectarkhypandroid.R;
import com.example.progectarkhypandroid.CardAdapter;
import com.example.progectarkhypandroid.Card;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.HashMap;

public class ColorsActivity extends AppCompatActivity implements CardAdapter.OnSpeak {

    private MediaPlayer mediaPlayer;
    private Map<String, Integer> soundMap;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_colors);

        initSoundMap();

        RecyclerView rv = findViewById(R.id.recycler_cards);
        rv.setLayoutManager(new GridLayoutManager(this, 1));

        ArrayList<Card> cards = sampleCards();
        CardAdapter adapter = new CardAdapter(cards, this, true); // флаг цветов
        rv.setAdapter(adapter);

    }



    private void initSoundMap() {
        soundMap = new HashMap<>();
        soundMap.put("Белый", R.raw.belyy);
        soundMap.put("Синий", R.raw.siniy);
        soundMap.put("Голубой", R.raw.goluboy);
        soundMap.put("Красный", R.raw.krasnyy);
        soundMap.put("Зелёный", R.raw.zelyonyy);
        soundMap.put("Жёлтый", R.raw.zhyoltyy);
        soundMap.put("Чёрный", R.raw.chyornyy);
        soundMap.put("Оранжевый", R.raw.oranzhevyy);
        soundMap.put("Фиолетовый", R.raw.fioletovyy);
        soundMap.put("Коричневый", R.raw.korichneviy);
        soundMap.put("Серый", R.raw.seryy);
        soundMap.put("Розовый", R.raw.rozoviy);
    }

    private ArrayList<Card> sampleCards() {
        ArrayList<Card> list = new ArrayList<>();
        list.add(new Card("Белый", "belyy", "blanco",  Color.parseColor("#FFFFFF")));
        list.add(new Card("Синий", "siniy", "azul",  Color.parseColor("#0000FF")));
        list.add(new Card("Голубой", "goluboy", "azul-claro",  Color.parseColor("#90D5FF")));
        list.add(new Card("Красный", "krasnyy", "rojo",  Color.parseColor("#FF0000")));
        list.add(new Card("Зелёный", "zelyonyy", "verde",  Color.parseColor("#00FF00")));
        list.add(new Card("Жёлтый", "zhyoltyy", "amarillo",  Color.parseColor("#FFFF00")));
        list.add(new Card("Чёрный", "chyornyy", "negro",  Color.parseColor("#000000")));
        list.add(new Card("Оранжевый", "oranzhevyy", "naranja",  Color.parseColor("#FFA500")));
        list.add(new Card("Фиолетовый", "fioletovyy", "morado",  Color.parseColor("#800080")));
        list.add(new Card("Коричневый", "korichneviy", "marron",  Color.parseColor("#7B3F00")));
        list.add(new Card("Серый", "seryy", "gris",  Color.parseColor("#808080")));
        list.add(new Card("Розовый", "rozoviy", "rosa",  Color.parseColor("#FFC0CB")));
        return list;
    }

    @Override
    public void onSpeak(String keyRaw) {

        String key = keyRaw.split("\\s+")[0];
        Integer resId = soundMap.get(key);

        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
        mediaPlayer = MediaPlayer.create(this, resId);
        mediaPlayer.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}