package at.musicManagement.models;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Album {
    private final String albumId;
    private String title;
    private String interpret;
    private MusicArt musicArt;
    private List<Track> tracks;

    public Album(String title, String interpret, MusicArt musicArt) {
        this.albumId = UUID.randomUUID().toString();
        this.title = title;
        this.interpret = interpret;
        this.musicArt = musicArt;
        this.tracks = new ArrayList<>();
    }

    public String getAlbumId() {
        return albumId;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getInterpret() {
        return interpret;
    }

    public void setInterpret(String interpret) {
        this.interpret = interpret;
    }

    public MusicArt getMusicArt() {
        return musicArt;
    }

    public void setMusicArt(MusicArt musicArt) {
        this.musicArt = musicArt;
    }

    public List<Track> getTracks() {
        return tracks;
    }

    @Override
    public String toString() {
        return this.title + "," + this.interpret + "," + this.musicArt;
    }
    public void addTrack(Track track){this.tracks.add(track);}

    public void removeTrack(String trackId){
        this.tracks.removeIf(track -> track.getTrackId().equals(trackId));
    }

    public int getTotalDuration(){
        return this.tracks.stream().mapToInt(Track::getDuration).sum();
    }
}
