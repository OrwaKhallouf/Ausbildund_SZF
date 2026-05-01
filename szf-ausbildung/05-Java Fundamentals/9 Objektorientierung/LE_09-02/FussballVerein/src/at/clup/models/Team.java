package at.clup.models;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Team {
    private static int totalTeams = 0;
    private final String teamId;
    private String name;
    private Trainer trainer;
    private final List<Player> players;

    public Team(String name) {
        this.teamId = UUID.randomUUID().toString();
        this.name = name;
        this.players = new ArrayList<>();
        totalTeams ++;
    }

    public Team(String teamId, String name) {
        this.teamId = teamId;
        this.name = name;
        this.players = new ArrayList<>();
    }

    public String getTeamId() {
        return teamId;
    }

    public static int getTotalTeams() {
        return totalTeams;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void setTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public void showPlayers() {
        for (int i = 0; i < players.size();i++){
            System.out.println((i +1) + "___" + players.get(i).getName() + " " + players.get(i).getSurname());
        }
    }
    public List<Player> getPlayers() {
        return players;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    @Override
    public String toString() {
        return String.format(
                "module.Team: %s%nTrainer: %s %s%nPlayers: %d",
                name, trainer.getName(), trainer.getSurname(), players.size()
        );
    }
}
