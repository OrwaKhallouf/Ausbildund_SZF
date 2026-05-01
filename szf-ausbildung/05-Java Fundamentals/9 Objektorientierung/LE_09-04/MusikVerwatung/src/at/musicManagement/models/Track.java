package at.musicManagement.models;

import java.util.UUID;

public class Track {
    private final String trackId;
    private String title;
    private String mp3Filename;
    private int duration;

    public Track(String title, String mp3Filename, int duration) {
        this.trackId = UUID.randomUUID().toString();
        this.title = title;
        this.mp3Filename = mp3Filename;
        this.duration = duration;
    }

    public String getTrackId() {
        return trackId;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMp3Filename() {
        return mp3Filename;
    }

    public void setMp3Filename(String mp3Filename) {
        this.mp3Filename = mp3Filename;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        if (duration > 0){
            this.duration = duration;
        }else {
            System.out.println("Laufzeit muss positiv sein\n");
        }
    }

    @Override
    public String toString() {
        return this.title+ "," + this.mp3Filename + "," + this.duration;
    }
}
