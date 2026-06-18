package com.example.russianfay;

public class Music {
    private String nameMusic;
    private String artist;
    private String durationMusic;

    public Music(String nameMusic, String artist, String durationMusic) {
        this.nameMusic = nameMusic;
        this.artist = artist;
        this.durationMusic = durationMusic;
    }

    public String getNameMusic() {
        return nameMusic;
    }

    public String getArtist() {
        return artist;
    }

    public String getDurationMusic() {
        return durationMusic;
    }

}
