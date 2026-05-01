import at.khallouf.validity.Validity;
import at.musicManagement.models.Album;
import at.musicManagement.models.MusicArt;
import at.musicManagement.models.Track;
import at.musicManagement.musicCollection.MusicCollection;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        int userChoice = -1;
        int myValue;
        String userChoiceStr;
        Album album;
        Track track;
        List<Album> albums;
        List<Track> tracks;
        Scanner scanner = new Scanner(System.in);
        Validity validity = new Validity();
        MusicCollection collection = new MusicCollection();
        String[] myMenu = {"-1- Album hinzufügen",
                "-2- Album löschen",
                "-3- Track hinzufügen",
                "-4- Track löschen",
                "-5- Album zeigen",
                "-6- Album Gesamtspieldauer zeigen",
                "-0- Programm beenden"};
        albums = collection.getAlbums();
        do {
            collection.myMenuList(myMenu);
            userChoiceStr = scanner.nextLine();
            if (validity.checkInt(userChoiceStr)){
                userChoice = Integer.parseInt(userChoiceStr);
                if (userChoice >= 0 && userChoice <= 6){
                    switch (userChoice){
                        case 1 ->{
                            String[] albumValues = collection.valueAlbumOrTrack("Interpret*in");
                            MusicArt[] musicArts = MusicArt.values();
                            for (int i = 0; i < MusicArt.values().length; i++){
                                System.out.println((i + 1) + "___" + musicArts[i]);
                            }
                            myValue = collection.intChoice("Wählen Sie bitte Musik art");
                            MusicArt musicArt = musicArts[myValue -1];
                            album = new Album(albumValues[0],albumValues[1],musicArt);
                            collection.addAlbum(album);
                        }
                        case 2 ->{
                            collection.showItems(albums);
                            album = collection.albumChoice("Drücken Sie Bitte Albumnummer zu löschen");
                            String albumID = album.getAlbumId();
                            collection.removeAlbum(albumID);
                        }
                        case 3 ->{
                            String[] trackValues = collection.valueAlbumOrTrack("mp3 Filename");
                            myValue = collection.intChoice("Geben Sie bitte die Laufzeit in Sekunden");
                            track = new Track(trackValues[0],trackValues[1],myValue);
                            album = collection.albumChoice("Drücken Sie Bitte Albumnummer, um Track hinzufügen");
                            album.addTrack(track);
                        }
                        case 4 ->{
                            collection.showItems(albums);
                            album = collection.albumChoice("Drücken Sie Bitte Albumnummer");
                            tracks = album.getTracks();
                            collection.showItems(tracks);
                            track = collection.trackChoice("Drücken Sie bitte Tracknummer zu löschen",tracks);
                            String trackId = track.getTrackId();
                            album.removeTrack(trackId);

                        }
                        case 5 -> collection.showItems(albums);
                        case 6 ->{
                            collection.showItems(albums);
                            album = collection.albumChoice("Drücken Sie Bitte Albumnummer für Gesamtspieldauer");
                            int totalDuration = album.getTotalDuration();
                            int minutes = totalDuration / 60;
                            int seconds = totalDuration % 60;
                            System.out.printf("Gesamtspieldauer von '%s': %d:%02d Minuten\n",
                                    album.getTitle(), minutes, seconds);
                        }
                    }
                }else {
                    System.out.println("Geben Sie bitte eine Zahl zwischen 0 und 6 ein\n");
                }
            }
        }while (userChoice != 0);
    }
}