package at.clup.models;

import java.util.ArrayList;
import java.util.List;

public class Association {
    private String name;
    private String address;
    private final List<Team> teams;
    private final List<Match> matches;

    public Association(String name, String address) {
        this.name = name;
        this.address = address;
        this.teams = new ArrayList<>();
        this.matches = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    public void showTeams() {
        for (Team team :teams){
            System.out.println(team);
        }
    }

    public void addTeam(Team team) {
        teams.add(team);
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
        return "at.clup.models.Association{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
