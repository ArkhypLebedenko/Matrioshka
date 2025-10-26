package com.example.progectarkhypandroid;

import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class NumbersActivity extends AppCompatActivity implements CardAdapter.OnSpeak {
    private MediaPlayer mediaPlayer;
    private Map<String, Integer> soundMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_numbers);

        initSoundMap();

        RecyclerView rv = findViewById(R.id.recycler_cards);
        rv.setLayoutManager(new GridLayoutManager(this, 2));

        ArrayList<Card> cards = sampleCards();
        CardAdapter adapter = new CardAdapter(cards, this, true);
        rv.setAdapter(adapter);

    }

    private void initSoundMap() {
        soundMap = new HashMap<>();
        soundMap.put("Один", R.raw.odin);
        soundMap.put("Два", R.raw.dva);
        soundMap.put("Три", R.raw.tri);
        soundMap.put("Четыре", R.raw.chetyre);
        soundMap.put("Пять", R.raw.pyat);
        soundMap.put("Шесть", R.raw.shest);
        soundMap.put("Семь", R.raw.sem);
        soundMap.put("Восемь", R.raw.vosem);
        soundMap.put("Девять", R.raw.devyat);
        soundMap.put("Десять", R.raw.desyat);
    }


    private ArrayList<Card> sampleCards() {
        ArrayList<Card> list = new ArrayList<>();
        list.add(new Card("Один", "odin", "uno",  Color.parseColor("#F8E1E7")));
        list.add(new Card("Два", "dva", "dos",  Color.parseColor("#FCE4EC")));
        list.add(new Card("Три", "tri", "tres",  Color.parseColor("#EDE7F6")));
        list.add(new Card("Четыре", "chetyre", "cuatro",  Color.parseColor("#E1F5FE")));
        list.add(new Card("Пять", "pyat'", "cinco",  Color.parseColor("#E0F2F1")));
        list.add(new Card("Шесть", "shest'", "seis",  Color.parseColor("#FFF3E0")));
        list.add(new Card("Семь", "sem'", "siete",  Color.parseColor("#FFF8E1")));
        list.add(new Card("Восемь", "vosem'", "ocho",  Color.parseColor("#F1F8E9")));
        list.add(new Card("Девять", "devyat'", "nueve",  Color.parseColor("#E8F5E9")));
        list.add(new Card("Десять", "desyat'", "diez",  Color.parseColor("#E0F2F1")));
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