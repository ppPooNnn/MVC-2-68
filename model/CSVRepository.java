package model;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CSVRepository {
    private static final String SHELTER_FILE = "Shelters.csv"; // File for Shelters
    private static final String CITIZEN_FILE = "Citizens.csv"; // File for Citizens

    // โหลดข้อมูลศูนย์พักพิงจากไฟล์ CSV
    public List<Shelter> loadShelters() {
        List<Shelter> shelters = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(SHELTER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    shelters.add(new Shelter(parts[0], parts[1], Integer.parseInt(parts[2]), parts[3]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return shelters;
    }

    public List<Citizen> loadCitizens() {
        List<Citizen> citizens = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(CITIZEN_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    citizens.add(new Citizen(parts[0], parts[1], Integer.parseInt(parts[2]), parts[3],
                            LocalDate.parse(parts[4]), parts[5]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return citizens;
    }

    public void saveCitizen(Citizen citizen) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(CITIZEN_FILE, true))) {
            pw.println(citizen.getId() + "," + citizen.getName() + "," + citizen.getAge() + "," +
                    citizen.getHealthStatus() + "," + citizen.getRegistrationDate() + "," + citizen.getType());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
