public class Cinema {
    boolean[][] places;                                         // 2D Array für Kinosaal mit Reihe Sitznummer Dimensionen
    public void cinemaHall(int row, int seat){
        places = new boolean[row][seat];
        for (int i = 0; i < row; i++){                          // Schleife, um die Reihen durchzuführen
            for (int j = 0; j < seat; j++){                     // Schleife, um die Sitzplätze durchzuführen
                places[i][j] = true;                            // Die Sitzplätze frei setzen
            }
        }
    }
    public int freePlaces(int row){                             // Methode, um die freie Plätze in eine Reihe zu rechnen
        int count = 0;
        for (boolean free: places[row]){                        // Alle Plätze in der Reihe durchführen
            if (free) count++;                                  // der Zähler um 1 erhöhen
        }
        return count;                                           // Freie Plätze Anzahl zurückgeben
    }
    public int allFreePlaces(){                                 // Methode, um alle freie Plätze zu rechnen
        int count = 0;
        for (int i = 0; i < places.length; i++){                // Schleife, um die Reihen durchzuführen
            count += freePlaces(i);                             // Alle freie Plätze zählen
        }
        return count;                                           // Freie Plätze Anzahl zurückgeben
    }
    public void freePlacesShow(){                               // Methode, um die freie Plätze auszugeben
        for (int i = 0; i < places.length; i++){                // Schleife, um die Reihen durchzuführen
            int free = freePlaces(i);                           // Anzahl die freie plätze ausgeben
            System.out.println(free + "freie Plätze in Reihe " + (i+1));
        }
    }
    public double percentage(){                                 // Methode, um die prozentuale Auslastung zu berechnen
        int all = places.length * places[0].length;             // Gesamtanzahl der Plätze (Reihen × Sitze pro Reihe)
        int free = allFreePlaces();                             // Gesamtzahl freier Plätze
        return 100.0 * (all - free) / all;                      // prozentuale Auslastung zurückgeben
    }
}
