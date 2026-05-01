package at.clup.models;

import java.util.ArrayList;
import java.util.List;

public class Player extends Person {
    private static int totalPlayers = 0;
    private String position;
    private int goals;
    private final List<Match> matches;

    public Player(String name, String surname, String birthday, String telefon, String address, String position) {
        super(name, surname, birthday, telefon, address);
        this.position = position;
        this.matches = new ArrayList<>();
        totalPlayers ++;
    }

    public Player(String personId, String name, String surname, String birthday, String telefon, String address, String position, int goals) {
        super(personId, name, surname, birthday, telefon, address);
        this.position = position;
        this.goals = goals;
        this.matches = new ArrayList<>();
    }

    public static int getTotalPlayers() {
        return totalPlayers;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getGoals() {
        return goals;
    }

    public void setGoals(int goals) {
        this.goals = goals;
    }
    public void showMatches() {
        for (Match match :matches){
            System.out.println(match);
        }
    }

    public void addMatch(Match match) {
        matches.add(match);
    }

    @Override
    public String toString() {
        return String.format(
                "%s%nPosition: %s%nTore: %d",
                super.toString(), position, goals
        );
    }

}
