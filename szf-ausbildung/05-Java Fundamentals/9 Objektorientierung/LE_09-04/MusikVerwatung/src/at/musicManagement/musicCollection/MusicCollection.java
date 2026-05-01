package at.musicManagement.musicCollection;

import at.khallouf.validity.Validity;
import at.musicManagement.models.Album;
import at.musicManagement.models.Track;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MusicCollection {
    private List<Album> albums;
    private Scanner scanner = new Scanner(System.in);
    private Validity validity = new Validity();

    public MusicCollection() {
        this.albums = new ArrayList<>();
    }

    public void addAlbum(Album album){this.albums.add(album);}

    public void removeAlbum(String albumId){
        this.albums.removeIf(album -> album.getAlbumId().equals(albumId));
    }

    public List<Album> getAlbums(){return this.albums;}

    public void myMenuList(String[] items){                         // Eine Methode, um Menülist zu erzeugen
        for (String item : items) {                                 // Alle Elemente in Array durchführen
            System.out.println(item);                               // Ein Element zeigen
        }
    }

    public String[] valueAlbumOrTrack(String myInput){
        String titel, fileNameOrInterpret;
        do {
            System.out.println("Geben Sie bitte einen Titel ein\n");
            titel = scanner.nextLine();
        } while (titel.isEmpty());
        do {
            System.out.printf("Geben Sie bitte %s ein\n",myInput);
            fileNameOrInterpret = scanner.nextLine();
        } while (fileNameOrInterpret.isEmpty());
        return new String[]{titel, fileNameOrInterpret};
    }

    public int intChoice(String myInput){                           // Eine Methode, um Integer Eingabe einzulesen
        int inputInt;
        while (true) {                                              // Schleife, für die Eingabe
            System.out.println(myInput +"\n");                      // Der Benutzer anfragen
            String userInput = this.scanner.nextLine();             // die Eingabe auslesen und als String speichern
            if (validity.checkInt(userInput)) {                     // Prüfen, ob die Eingabe Integer ist durch mein Validierenklasse
                inputInt = Integer.parseInt(userInput);             // Die Eingabe zu Integer umwandeln
                break;                                              // Schleife beenden
            }else {                                                 // Fehlermeldung bei falsche eingabe
                System.out.println("Bitte nur ganze Zahl eingeben\n");
            }
        }
        return inputInt;                                            // Die Eingebe als Integer zurückgeben
    }
    public Album albumChoice(String myRequest){
        Album album;
        while (true) {
            int myValue = intChoice(myRequest);
            if (myValue > 0 && myValue < (this.albums.size() + 1)) {
                album = this.albums.get(myValue - 1);
                break;
            }else {
                System.out.println("Wählen Sie bitte eine gültige Albumnummer\n");
            }
        }
        return album;
    }
    public Track trackChoice(String myRequest, List<Track> tracks){
        Track track;
        while (true) {
            int myValue = intChoice(myRequest);
            if (myValue > 0 && myValue < (tracks.size() + 1)) {
                track = tracks.get(myValue - 1);
                break;
            }else {
                System.out.println("Wählen Sie bitte eine gültige Tracknummer\n");
            }
        }
        return track;
    }
    public <T> void showItems(List<T> items){
        for (int i = 0; i < items.size(); i++){
            System.out.println((i + 1) + "___" + items.get(i));
        }
    }
}
