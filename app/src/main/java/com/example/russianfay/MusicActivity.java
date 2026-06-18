package com.example.russianfay;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;

import com.example.russianfay.Music;
import com.example.russianfay.MusicAdapter;
import com.example.russianfay.databinding.ActivityMusicBinding;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class MusicActivity extends AppCompatActivity implements MusicAdapter.OnItemClick {
    MediaPlayer mediaPlayer;
    //
    ArrayList<Music> musicArrayList;
    ArrayList<String> nameMusicList;
    ArrayList<String> artistMusicList;
    ArrayList<Integer> durationMusicList;
    ArrayList<String> pathMusicList;
    MusicAdapter musicAdapter;
    ActivityMusicBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMusicBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        //отключаем нижнюю панель навигации - начало
        Window w = getWindow();
        w.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        //отключаем нижнюю панель навигации - конец
        initPlayerButton();
        musicArrayList = new ArrayList<>();
        nameMusicList = new ArrayList<>();
        artistMusicList = new ArrayList<>();
        durationMusicList = new ArrayList<>();
        pathMusicList = new ArrayList<>();
        binding.ivCancel.setOnClickListener(v -> {
            onBackPressed();
        });
        // Метод получающий данные из бд юзера - начало
        ContentResolver contentResolver = getContentResolver();
        Uri audioUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        String[] projection = {
                MediaStore.Audio.Media.TITLE,
                MediaStore.Audio.Media.ARTIST,
                MediaStore.Audio.Media.DURATION,
                MediaStore.Audio.Media.DATA
        };
        Cursor cursor = contentResolver.query(audioUri, projection, null, null, null);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                String nameMusic = cursor.getString(cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.TITLE));
                String artist = cursor.getString(cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.ARTIST));
                String durationStr = cursor.getString(cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DURATION));
                int duration = Integer.parseInt(durationStr);
                String path = cursor.getString(cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DATA));

                nameMusicList.add(nameMusic);
                artistMusicList.add(artist);
                durationMusicList.add(duration);
                pathMusicList.add(path);
            }
        }
// Метод получающий данные из бд юзера - конец


        for (int i = 0; i < nameMusicList.size(); i++) {

            String formDur = formatDuration(durationMusicList.get(i));
            musicArrayList.add(
                    new Music(nameMusicList.get(i),
                            artistMusicList.get(i),
                            formDur));
        }

        musicAdapter = new MusicAdapter(musicArrayList, this, this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        binding.rvMusic.setLayoutManager(linearLayoutManager);
        binding.rvMusic.setAdapter(musicAdapter);
    }

    @Override
    public void onMusicClick(int position) {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            stopPlay();
        }
        startMusic(position);
    }

    //методы для работы с музыкой - начало
    private void startMusic(int position) {
        Uri uri = Uri.fromFile(new File(pathMusicList.get(position)));
        mediaPlayer = MediaPlayer.create(this, uri);
        mediaPlayer.start();
    }

    private void stopPlay() {
        mediaPlayer.stop();
        try {
            mediaPlayer.prepare();
            mediaPlayer.seekTo(0);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void initPlayerButton() {
        binding.ivStart.setOnClickListener(v -> {
            if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
                mediaPlayer.start();
            }
        });
        binding.ivStop.setOnClickListener(v -> {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        });
    }
    //методы для работы с музыкой - конец

    //метод преобразующий миллисекунды в минуты и секунды - начало
    String formatDuration(long milliseconds) {
        long seconds = milliseconds / 1000;
        long minutes = seconds / 60;

        seconds = seconds % 60;

        StringBuilder result = new StringBuilder();
        if (minutes < 10) {
            result.append("0").append(minutes).append(":");
        } else {
            result.append(minutes).append(":");
        }
        if (seconds < 10) {
            result.append("0").append(seconds);
        } else {
            result.append(seconds);
        }
        return result.toString();
    }
//метод преобразующий миллисекунды в минуты и секунды - конец

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
    }
}