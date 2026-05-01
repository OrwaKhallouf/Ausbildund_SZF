public class Main {
    public static void main(String[] args) {
    Cinema cinema = new Cinema();
    cinema.cinemaHall(10,10);
    cinema.freePlacesShow();
        System.out.println("Prozentuale Auslastung: " + cinema.percentage() + "%");
    }
}