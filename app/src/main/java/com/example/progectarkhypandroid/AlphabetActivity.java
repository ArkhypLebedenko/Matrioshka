package com.example.progectarkhypandroid;

import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class AlphabetActivity extends AppCompatActivity implements CardAdapter.OnSpeak {
    private MediaPlayer mediaPlayer;
    private Map<String, Integer> soundMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alphabet);

        initSoundMap();

        RecyclerView rv = findViewById(R.id.recycler_cards);


        rv.setLayoutManager(new GridLayoutManager(this, 3));

        ArrayList<Card> cards = sampleCards();
        CardAdapter adapter = new CardAdapter(cards, this, true);
        rv.setAdapter(adapter);
    }

    private void initSoundMap() {
        soundMap = new HashMap<>();
        // Буквы имена файлов res/raw/иa.mp3
        soundMap.put("А", R.raw.a);
        soundMap.put("Б", R.raw.be);
        soundMap.put("В", R.raw.ve);
        soundMap.put("Г", R.raw.ge);
        soundMap.put("Д", R.raw.de);
        soundMap.put("Е", R.raw.ye);
        soundMap.put("Ж", R.raw.zhe);
        soundMap.put("З", R.raw.ze);
        soundMap.put("И", R.raw.i);
        soundMap.put("Й", R.raw.y);
        soundMap.put("К", R.raw.ka);
        soundMap.put("Л", R.raw.el);
        soundMap.put("М", R.raw.em);
        soundMap.put("Н", R.raw.en);
        soundMap.put("О", R.raw.o);
        soundMap.put("П", R.raw.pe);
        soundMap.put("Р", R.raw.er);
        soundMap.put("С", R.raw.es);
        soundMap.put("Т", R.raw.te);
        soundMap.put("У", R.raw.u);
        soundMap.put("Ф", R.raw.ef);
        soundMap.put("Х", R.raw.kha);
        soundMap.put("Ц", R.raw.tse);
        soundMap.put("Ч", R.raw.che);
        soundMap.put("Ш", R.raw.sha);
        soundMap.put("Щ", R.raw.shcha);
        soundMap.put("Ъ", R.raw.tvyordy);
        soundMap.put("Ы", R.raw.yery);
        soundMap.put("Ь", R.raw.myagki);
        soundMap.put("Э", R.raw.e);
        soundMap.put("Ю", R.raw.yu);
        soundMap.put("Я", R.raw.ya);
    }



    private ArrayList<Card> sampleCards() {
        ArrayList<Card> list = new ArrayList<>();
        list.add(new Card("А а", "a", "a",  Color.parseColor("#F8E1E7")));
        list.add(new Card("Б б", "be", "b",  Color.parseColor("#FCE4EC")));
        list.add(new Card("В в", "ve", "v",  Color.parseColor("#EDE7F6")));
        list.add(new Card("Г г", "ge", "g",  Color.parseColor("#E1F5FE")));
        list.add(new Card("Д д", "de", "d",  Color.parseColor("#E0F2F1")));
        list.add(new Card("Е е", "ye", "ye",  Color.parseColor("#FFF3E0")));
        list.add(new Card("Ж ж", "zhe", "zh",  Color.parseColor("#FFF8E1")));
        list.add(new Card("З з", "ze", "z",  Color.parseColor("#F1F8E9")));
        list.add(new Card("И и", "i", "i",  Color.parseColor("#E8F5E9")));
        list.add(new Card("Й й", "y", "y",  Color.parseColor("#E0F2F1")));
        list.add(new Card("К к", "ka", "k",  Color.parseColor("#E1F5FE")));
        list.add(new Card("Л л", "el", "l",  Color.parseColor("#EDE7F6")));
        list.add(new Card("М м", "em", "m",  Color.parseColor("#FCE4EC")));
        list.add(new Card("Н н", "en", "n",  Color.parseColor("#F8E1E7")));
        list.add(new Card("О о", "o", "o",  Color.parseColor("#FFF3E0")));
        list.add(new Card("П п", "pe", "p",  Color.parseColor("#FFF8E1")));
        list.add(new Card("Р р", "er", "r",  Color.parseColor("#F1F8E9")));
        list.add(new Card("С с", "es", "s",  Color.parseColor("#E8F5E9")));
        list.add(new Card("Т т", "te", "t",  Color.parseColor("#E0F2F1")));
        list.add(new Card("У у", "u", "u",  Color.parseColor("#E1F5FE")));
        list.add(new Card("Ф ф", "ef", "f",  Color.parseColor("#EDE7F6")));
        list.add(new Card("Х х", "kha", "kh", Color.parseColor("#FCE4EC")));
        list.add(new Card("Ц ц", "tse", "ts", Color.parseColor("#F8E1E7")));
        list.add(new Card("Ч ч", "che", "ch", Color.parseColor("#FFF3E0")));
        list.add(new Card("Ш ш", "sha", "sh",  Color.parseColor("#FFF8E1")));
        list.add(new Card("Щ щ", "shcha", "shch", Color.parseColor("#F1F8E9")));
        list.add(new Card("Ъ ъ", "tvyordy znak", "",  Color.parseColor("#E8F5E9")));
        list.add(new Card("Ы ы", "yery", "y",  Color.parseColor("#E0F2F1")));
        list.add(new Card("Ь ь", "myagki znak", "",  Color.parseColor("#E1F5FE")));
        list.add(new Card("Э э", "e", "e", Color.parseColor("#EDE7F6")));
        list.add(new Card("Ю ю", "yu", "yu",  Color.parseColor("#FCE4EC")));
        list.add(new Card("Я я", "ya", "ya", Color.parseColor("#F8E1E7")));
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
