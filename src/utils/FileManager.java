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
        System.out.println("load called");
        load(STATIONS_FILE, "stations", Station::fromFileString, stations, null);
        if(stations.isEmpty()||(stations.size()==1&&stations.get(0).getStationId().equals("000"))){
            stations.clear();
            createDefaultStation();
        }
    }

    public static void saveStations() {
        save(STATIONS_FILE, "stations", stations, Station::toFileString);
    }

    private static void createDefaultStation() {
        System.out.println("create called");

        stations.clear();

     // Line 1: Helwan to New El Marg
        String[] line1 = {
           "Helwan",
            "Ain Helwan",
            "Helwan University",
            "Wadi Hof",
            "Hadayek Helwan",
            "El Maasara",
            "Tora El Asmant",
            "Kotsika",
            "Tora El Balad",
            "Maadi Barracks",
            "Maadi",
            "Hadayek El Maadi",
            "Dar El Salam",
            "El Zahraa",
            "Mar Girgis",
            "El Malek El Saleh",
            "Sayeda Zeinab",
            "Saad Zaghloul",
            "Sadat",
            "Gamal Abdel Nasser",
            "Ahmed Orabi",
            "Al Shohadaa",
            "Ghamra",
            "El Demerdash",
            "Manshiet El Sadr",
            "Kobri El Qobba",
            "Hammamat El Qobba",
            "Saray El Qobba",
            "Hadayek El Zeitoun",
            "Helmiet El Zeitoun",
            "El Matareya",
            "Ain Shams",
            "Ezbet El Nakhl",
            "El Marg",
            "New El Marg"
        };

        for (String name : line1) {
            addStationIfMissing(name);
        }

        // Line 2: Shubra El Kheima to El Mounib
        String[] line2 = {
            "Shubra El Kheima",
            "Faculty of Agriculture",
            "El Mazallat",
            "Khalafawy",
            "Saint Teresa",
            "Rod El Farag",
            "Massara",
            "Al Shohadaa",
            "Attaba",
            "Mohamed Naguib",
            "Sadat",
            "Opera",
            "Dokki",
            "El Bohouth",
            "Cairo University",
            "Faisal",
            "Giza",
            "Omm El-Masryeen",
            "Sakiat Mekki",
            "El Mounib"
        };

        for (String name : line2) {
            addStationIfMissing(name);
        }
     // Line 3: Adly Mansour to Kit Kat
        String[] line3 = {
            "Adly Mansour",
            "El Haykestep",
            "Omar Ibn El-Khattab",
            "Qubaa",
            "Hesham Barakat",
            "El-Nozha",
            "Nadi El-Shams",
            "Alf Maskan",
            "Heliopolis",
            "Haroun",
            "Al-Ahram",
            "Koleyet El-Banat",
            "Stadium",
            "Fair Zone",
            "Abbassia",
            "Abdou Pasha",
            "El Geish",
            "Bab El Shaaria",
            "Attaba",
            "Gamal Abdel Nasser",
            "Maspero",
            "Safaa Hegazy",
            "Kit Kat",
            "Sudan",
            "Imbaba",
            "El-Bohy",
            "El-Qawmia",
            "Ring Road",
            "Rod El-Farag Corridor",
            "Tawfikia",
            "Wadi El-Nile",
            "Gamat El-Dowal",
            "Boulaq El-Dakrour",
            "Cairo University"
        };

        for (String name : line3) {
            addStationIfMissing(name);
        }
        saveStations();
    }
    private static Station getStationByName(String name){
        for(Station station : stations){
            if(station.getName().equalsIgnoreCase(name)){
                return station;
            }
        }
        return null;
    }

    private static void addStationIfMissing(String name) {

        for (Station s : stations) {
            if (s.getName().equalsIgnoreCase(name)) {
                return;
            }
        }

        String id = String.format("ST%03d", stations.size() + 1);

        stations.add(new Station(id, name, "Greater Cairo"));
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
        lines.clear();
        MetroLine line1 = new MetroLine("L1","Line 1");
        String[] line1Names = {
            "Helwan",
            "Ain Helwan",
            "Helwan University",
            "Wadi Hof",
            "Hadayek Helwan",
            "El Maasara",
            "Tora El Asmant",
            "Kotsika",
            "Tora El Balad",
            "Maadi Barracks",
            "Maadi",
            "Hadayek El Maadi",
            "Dar El Salam",
            "El Zahraa",
            "Mar Girgis",
            "El Malek El Saleh",
            "Sayeda Zeinab",
            "Saad Zaghloul",
            "Sadat",
            "Gamal Abdel Nasser",
            "Ahmed Orabi",
            "Al Shohadaa",
            "Ghamra",
            "El Demerdash",
            "Manshiet El Sadr",
            "Kobri El Qobba",
            "Hammamat El Qobba",
            "Saray El Qobba",
            "Hadayek El Zeitoun",
            "Helmiet El Zeitoun",
            "El Matareya",
            "Ain Shams",
            "Ezbet El Nakhl",
            "El Marg",
            "New El Marg"
        };
        for(String name : line1Names){
            Station station = getStationByName(name);
            if(station!=null){
                line1.addStation(station);
            }
            else{
                System.out.println("Station Not Found:"+name);
            }
        }
        lines.add(line1);
        MetroLine line2 = new MetroLine("L2","Line 2");
        String[] line2Names={
            "Shubra El Kheima",
            "Faculty of Agriculture",
            "El Mazallat",
            "Khalafawy",
            "Saint Teresa",
            "Rod El Farag",
            "Massara",
            "Al Shohadaa",
            "Attaba",
            "Mohamed Naguib",
            "Sadat",
            "Opera",
            "Dokki",
            "El Bohouth",
            "Cairo University",
            "Faisal",
            "Giza",
            "Omm El-Masryeen",
            "Sakiat Mekki",
            "El Mounib"
        };
        for(String name : line2Names){
            Station station = getStationByName(name);
            if(station!=null){
                line2.addStation(station);
            }
            else{
                System.out.println("Station not found"+name);
            }
        }
        lines.add(line2);
        MetroLine line3 = new MetroLine("L3","Line 3");
        String[] line3Names ={
            "Adly Mansour",
            "El Haykestep",
            "Omar Ibn El-Khattab",
            "Qubaa",
            "Hesham Barakat",
            "El-Nozha",
            "Nadi El-Shams",
            "Alf Maskan",
            "Heliopolis",
            "Haroun",
            "Al-Ahram",
            "Koleyet El-Banat",
            "Stadium",
            "Fair Zone",
            "Abbassia",
            "Abdou Pasha",
            "El Geish",
            "Bab El Shaaria",
            "Attaba",
            "Gamal Abdel Nasser",
            "Maspero",
            "Safaa Hegazy",
            "Kit Kat"
        };
         for(String name : line3Names){
            Station station = getStationByName(name);
            if(station!=null){
                line3.addStation(station);
            }
            else{
                System.out.println("Station not found"+name);
            }
        }
        
        
        ArrayList<Station> branch1 = new ArrayList<>();

        String[] branch1Names = {
            "Kit Kat",
            "Sudan",
            "Imbaba",
            "El-Bohy",
            "El-Qawmia",
            "Ring Road",
            "Rod El-Farag Corridor"
        };

        for (String name : branch1Names) {
            Station station = getStationByName(name);

            if (station != null) {
                branch1.add(station);
            } else {
                System.out.println("Station not found: " + name);
            }
        }
        line3.addBranch(branch1);
        
        ArrayList<Station> branch2 = new ArrayList<>();

        String[] branch2Names = {
            "Kit Kat",
            "Tawfikia",
            "Wadi El-Nile",
            "Gamat El-Dowal",
            "Boulaq El-Dakrour",
            "Cairo University"
        };

        for (String name : branch2Names) {
            Station station = getStationByName(name);

            if (station != null) {
                branch2.add(station);
            } else {
                System.out.println("Station not found: " + name);
            }
        }

        line3.addBranch(branch2);

        
        lines.add(line3);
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
