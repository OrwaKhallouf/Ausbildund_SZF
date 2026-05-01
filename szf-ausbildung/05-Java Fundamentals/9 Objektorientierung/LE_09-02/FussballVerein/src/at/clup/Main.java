package at.clup;
import at.clup.datenbank.*;
import at.clup.models.*;
import at.clup.operations.MyMethod;
import at.khallouf.validity.Validity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        int userChoice = -1;
        String userChoiceStr;
        Team team ;
        List<Object> items = new ArrayList<>();
        List<Team>teams = new ArrayList<>();
        MyMethod operations = new MyMethod();
        Validity validity = new Validity();
        DatabaseManager db = new DatabaseManager();
        PlayerDb playerDb = new PlayerDb();
        TrainerDb trainerDb = new TrainerDb();
        TeamDb teamDb = new TeamDb();
        MatchDb matchDb = new MatchDb();
        Scanner scanner = new Scanner(System.in);
        String[] myMenu = {"-1- Mannschaft hinzufügen",
                "-2- Trainer hinzufügen",
                "-3- Spieler hinzufügen",
                "-4- Spiel hinzufügen",
                "-5- Mannschaft zeigen",
                "-6- Trainer zeigen",
                "-7- Spieler zeigen",
                "-0- Programm beenden"};
        do {
            int teamPosition;
            operations.myMenuList(myMenu);
            userChoiceStr = scanner.nextLine();
            if (validity.checkInt(userChoiceStr)) {
                userChoice = Integer.parseInt(userChoiceStr);
                if (userChoice >= 0 && userChoice <= 8) {
                    switch (userChoice) {
                        case 1 -> {
                            while (true) {
                                System.out.println("Geben Sie bitte der Name Ihre Mannschaft ein\n");
                                String teamName = scanner.nextLine();
                                if (!teamName.isEmpty()) {
                                    team = new Team(teamName);
                                    teamDb.insertTeam(team);
                                    System.out.println("Eine Mannschaft ist erfolgreich eingefügt wurde\n");
                                    break;
                                } else {
                                    System.out.println("Der Name darf nicht leer sein\n");
                                }
                            }
                        }
                        case 2 -> {
                            Trainer trainer = (Trainer) operations.createPerson(2);
                            trainerDb.insertTrainer(trainer);
                            items = db.showItems(3);
                            operations.showItems(items);
                            teamPosition = operations.intChoice("Drücken Sie bitte Mannschaftsnummer, um Trainer zu setzen");
                            team = (Team) items.get(teamPosition -1);
                            db.insertId(team.getTeamId(),trainer.getPersonId(),2);
                            System.out.println("Ein Trainer ist erfolgreich eingefügt wurde\n");
                        }
                        case 3 -> {
                            Player player = (Player) operations.createPerson(1);
                            playerDb.insertPlayer(player);
                            items = db.showItems(3);
                            operations.showItems(items);
                            teamPosition = operations.intChoice("Drücken Sie bitte die Mannschaftsnummer, um Spieler zu stellen");
                            team = (Team) items.get(teamPosition -1);
                            db.insertId(team.getTeamId(),player.getPersonId(),1);
                            System.out.println("Ein Spieler ist erfolgreich eingefügt wurde\n");
                        }
                        case 4 -> {
                            if (items.size() >= 2) {
                                String date;
                                Team firstTeam, secondTeam;
                                int firstGoals, secondGoals;
                                do {
                                    System.out.println("Geben Sie bitte das Spieldatum ein (TT.MM.JJJJ):");
                                    date = scanner.nextLine();
                                    if (validity.checkDate(date)) {
                                        while (true) {
                                            items = db.showItems(3);
                                            operations.showItems(items);
                                            teamPosition = operations.intChoice("Drücken Sie bitte die erste Mannschaftsnummer");
                                            firstTeam = (Team) items.get(teamPosition -1);
                                            items = db.showItems(3);
                                            operations.showItems(items);
                                            teamPosition = operations.intChoice("Drücken Sie bitte die zweite Mannschaftsnummer");
                                            secondTeam = (Team) items.get(teamPosition -1);
                                            if (!Objects.equals(firstTeam.getName(), secondTeam.getName())) {
                                                break;
                                            }else {
                                                System.out.println("Bitte andere Mannschaft wählen\n");
                                            }
                                        }
                                        firstGoals = operations.intChoice("Geben Sie bitte die erste Mannschaft Tore ein\n");
                                        secondGoals = operations.intChoice("Geben Sie bitte die zweite Mannschaft Tore ein\n");
                                        Match match = new Match(firstTeam,secondTeam,date,firstGoals,secondGoals);
                                        matchDb.insertMatch(match);
                                        System.out.println("Ein Spiel ist erfolgreich eingefügt wurde\n");
                                    }else {
                                        System.out.println("Ungültige Datum\n");
                                    }
                                }while (!validity.checkDate(date));
                            } else {
                                System.out.println("Es gibt nur eine Mannschaft in Ihrem Verein\n");
                            }
                        }
                        case 5 ->{
                            items =db.showItems(3);
                            for (Object object: items){
                                if (object instanceof Team){
                                    teams.add((Team) object);
                                }
                            }
                            operations.itemsView(teams,"");
                        }
                        case 6 -> db.showItems(2);
                        case 7 -> db.showItems(1);
                    }
                }else {
                    System.out.println("Geben Sie bitte eine Zahl zwischen 0 und 8 ein\n ");
                }
            }else {
                System.out.println("Geben Sie bitte nur eine ganze Zahl ein\n");
            }
        } while (userChoice != 0);
    }
}

