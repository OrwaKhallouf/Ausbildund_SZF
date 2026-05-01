package at.fuhrpark.operations;
import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ArrayList;

import at.fuhrpark.datenBank.DatabaseManager;
import at.fuhrpark.models.employee.Driver;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;


public class FileManager {
    public FileManager() {
    }
    public void txtFile() {
        String data = "Dies ist eine Zeile Text.";
        try (FileWriter writer = new FileWriter("data.txt")) {
            writer.write(data);
            System.out.println("Datei gespeichert!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void txtEdit() throws IOException {
        String filePath = "data.txt";
        // Datei einlesen
        List<String> lines = Files.readAllLines(Paths.get(filePath));
        // Zeilen ändern (z.B. Text ersetzen)
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).contains("Hallo")) {
                lines.set(i, lines.get(i).replace("Hallo", "Hi"));
            }
        }
        // Datei wieder speichern
        Files.write(Paths.get(filePath), lines);
        System.out.println("Datei bearbeitet!");
    }
    public void csvFile(){
        String[] header = {"Name", "Alter", "Stadt"};
        String[][] data = {
                {"Anna", "25", "Berlin"},
                {"Tom", "30", "München"},
                {"Lena", "28", "Hamburg"}
        };
        try (FileWriter writer = new FileWriter("data.csv")) {
            // Header
            writer.append(String.join(",", header)).append("\n");
            // Daten
            for (String[] row : data) {
                writer.append(String.join(",", row)).append("\n");
            }
            System.out.println("CSV-Datei gespeichert!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void csvEdit() throws IOException {
        String filePath = "data.csv";
        List<String> lines = new ArrayList<>();

        // Datei einlesen
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Beispiel: Alter erhöhen, wenn Name "Tom"
                if (line.startsWith("Tom,")) {
                    String[] parts = line.split(",");
                    parts[1] = String.valueOf(Integer.parseInt(parts[1]) + 1);
                    line = String.join(",", parts);
                }
                lines.add(line);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // Datei überschreiben
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }
        }

        System.out.println("CSV-Datei bearbeitet!");
    }
    public void jsonFile(){
        Driver[] drivers = {
                new Driver("Anna","Musterfrau", "25.10.1976","0675849473", "Berlin"),
                new Driver("Tom", "Mustermann" ,"20.01.1982","0675849473", "München")
        };
        Gson gson = new Gson();
        try (FileWriter writer = new FileWriter("data.json")) {
            gson.toJson(drivers, writer);
            System.out.println("JSON-Datei gespeichert!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void jsonEdit() throws IOException {
        Gson gson = new Gson();
        String filePath = "data.json";

        // JSON einlesen
        Reader reader = new FileReader(filePath);
        Type listType = new TypeToken<List<Driver>>() {}.getType();
        List<Driver> drivers = gson.fromJson(reader, listType);
        reader.close();

        // Bearbeiten: z.B. Alter von "Tom" erhöhen
        for (Driver driver : drivers) {
            if (driver.getName().equals("Tom")) {
                driver.setName("Orwa");
            }
        }
        // JSON wieder speichern
        Writer writer = new FileWriter(filePath);
        gson.toJson(drivers, writer);
        writer.close();

        System.out.println("JSON-Datei bearbeitet!");
    }
    public void dateSave() throws SQLException {
        String input = "31.12.2025"; // tt.mm.jjjj
        DatabaseManager dp = new DatabaseManager();
        Connection connection;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        LocalDate localDate = LocalDate.parse(input, formatter);

        String sqlOrder = "INSERT INTO kunden (geburtsdatum) VALUES (?)";
        try {
            connection = dp.connect();
            PreparedStatement statement = connection.prepareStatement(sqlOrder);
            statement.setDate(1, java.sql.Date.valueOf(localDate));
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dp.disconnect();
    }

}
