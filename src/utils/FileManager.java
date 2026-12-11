package utils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.function.Function;
import models.*;

public class FileManager {
    private static final String USERS_FILE = "users.txt";
    private static final String STATIONS_FILE = "stations.txt";
    private static final String LINES_FILE = "lines.txt";
    private static final String TRAINS_FILE = "trains.txt";
    private static final String SCHEDULE_FILE = "schedule.txt";
    private static final String TICKETS_FILE = "tickets.txt";

    public static ArrayList<User> users = new ArrayList<>();
    public static ArrayList<Station> stations = new ArrayList<>();
    public static ArrayList<MetroLine> lines = new ArrayList<>();
    public static ArrayList<Train> trains = new ArrayList<>();
    public static ArrayList<TripSchedule> schedules = new ArrayList<>();
    public static ArrayList<Ticket> tickets = new ArrayList<>();

    public static void loadAll() {
        loadUsers();
        loadStations();
        loadLines();
        loadTrain();
        loadSchedules();
        loadTickets();
    }

    public static void saveAll() {
        saveUsers();
        saveStations();
        saveLines();
        saveTrain();
        saveSchedules();
        saveTickets();
    }

    //---------- shared file helpers

    private static <T> void save(String file, String label, ArrayList<T> list, Function<T, String> toText) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (T item : list) {
                writer.write(toText.apply(item));
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving " + label + ": " + e.getMessage());
        }
    }

    private static <T> void load(String file, String label, Function<String, T> parse,
                                 ArrayList<T> list, Runnable createDefault) {
        list.clear();
        File source = new File(file);

        if (source.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(source))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) {
                        continue;
                    }
                    T item = parse.apply(line);
                    if (item != null) {
                        list.add(item);
                    }
                }
            } catch (IOException e) {
                System.out.println("Error loading " + label + ": " + e.getMessage());
            }
        }

        if (list.isEmpty() && createDefault != null) {
            createDefault.run();
        }
    }

    //---------- users

    public static void loadUsers() {
        load(USERS_FILE, "users", FileManager::parseUser, users, FileManager::createDefaultUsers);
    }

    public static void saveUsers() {
        save(USERS_FILE, "users", users, User::toFileString);
    }

    private static User parseUser(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 5) {
            return null;
        }
        if (parts[4].equalsIgnoreCase("ADMIN")) {
            return new Admin(parts[0], parts[1], parts[2], parts[3]);
        }
        if (parts[4].equalsIgnoreCase("STAFF")) {
            return new Staff(parts[0], parts[1], parts[2], parts[3]);
        }
        return null;
    }

    private static void createDefaultUsers() {
        users.add(new Admin("A1", "System Admin", "admin", "123"));
        users.add(new Staff("S1", "Metro Staff", "staff", "123"));
        saveUsers();
    }

    public static User authenticate(String username, String password) {
        for (User u : users) {
            if (u.getUserUsername().equals(username) && u.getUserPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    //---------- stations

    public static void loadStations() {
        load(STATIONS_FILE, "stations", Station::fromFileString, stations, FileManager::createDefaultStation);
    }

    public static void saveStations() {
        save(STATIONS_FILE, "stations", stations, Station::toFileString);
    }

    private static void createDefaultStation() {
        stations.add(new Station("000", "default", "yesItsInMars"));
        saveStations();
    }

    //---------- metro lines

    public static void loadLines() {
        load(LINES_FILE, "metrolines", line -> MetroLine.fromFileString(line, stations),
                lines, FileManager::createDefaultLine);
    }

    public static void saveLines() {
        save(LINES_FILE, "metrolines", lines, MetroLine::toFileString);
    }

    private static void createDefaultLine() {
        lines.add(new MetroLine("000", "default", stations));
        saveLines();
    }

    //---------- trains

    public static void loadTrain() {
        load(TRAINS_FILE, "trains", Train::fromFileString, trains, FileManager::createDefaultTrain);
    }

    public static void saveTrain() {
        save(TRAINS_FILE, "trains", trains, Train::toFileString);
    }

    private static void createDefaultTrain() {
        trains.add(new Train("000", 0, "Trash"));
        saveTrain();
    }

    //---------- schedules

    public static void loadSchedules() {
        load(SCHEDULE_FILE, "schedules", TripSchedule::fromFileString, schedules, null);
    }

    public static void saveSchedules() {
        save(SCHEDULE_FILE, "schedules", schedules, TripSchedule::toFileString);
    }

    //---------- tickets

    public static void loadTickets() {
        load(TICKETS_FILE, "tickets", Ticket::fromFileString, tickets, null);
    }

    public static void saveTickets() {
        save(TICKETS_FILE, "tickets", tickets, Ticket::toFileString);
    }

    //---------- checks

    public static boolean hasScheduleConflict(TripSchedule newTrip) {
        for (TripSchedule existing : schedules) {
            if (existing.getTripId().equals(newTrip.getTripId())) {
                continue;
            }
            if (newTrip.conflictsWith(existing)) {
                return true;
            }
        }
        return false;
    }
}
