package at.clup.models;

import java.util.UUID;

public class Match {
    private final String matchId;
    private Team firstTeam;
    private Team secondTeam;
    private String date;
    private int firstGoals;
    private int secondGoals;

    public Match(Team firstTeam, Team secondTeam, String date, int firstGoals, int secondGoals) {
        this.matchId = UUID.randomUUID().toString();
        this.firstTeam = firstTeam;
        this.secondTeam = secondTeam;
        this.date = date;
        this.firstGoals = firstGoals;
        this.secondGoals = secondGoals;
    }

    public Match(String matchId, Team firstTeam, Team secondTeam, String date, int firstGoals, int secondGoals) {
        this.matchId = matchId;
        this.firstTeam = firstTeam;
        this.secondTeam = secondTeam;
        this.date = date;
        this.firstGoals = firstGoals;
        this.secondGoals = secondGoals;
    }

    public String getMatchId() {
        return matchId;
    }

    public Team getFirstTeam() {
        return firstTeam;
    }

    public void setFirstTeam(Team firstTeam) {
        this.firstTeam = firstTeam;
    }

    public Team getSecondTeam() {
        return secondTeam;
    }

    public void setSecondTeam(Team secondTeam) {
        this.secondTeam = secondTeam;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getFirstGoals() {
        return firstGoals;
    }

    public void setFirstGoals(int firstGoals) {
        this.firstGoals = firstGoals;
    }

    public int getSecondGoals() {
        return secondGoals;
    }

    public void setSecondGoals(int secondGoals) {
        this.secondGoals = secondGoals;
    }

    public String getResult() {
        return firstTeam + " " + firstGoals + " : " + secondGoals + " " + secondTeam;
    }

    public void setResult(int firstGoals, int secondGoals) {
        this.firstGoals = firstGoals;
        this.secondGoals = secondGoals;
    }
    @Override
    public String toString() {
        return getResult() + " am " + date;
    }
}
