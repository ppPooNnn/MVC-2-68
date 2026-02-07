package controller;

import model.*;

import java.time.LocalDate;
import java.util.*;

public class ShelterController {
    private List<Shelter> shelters;
    private List<Citizen> citizens;
    private List<Assignment> assignments;
    private CSVRepository repository;

    public ShelterController() {
        this.repository = new CSVRepository();
        loadData();
    }

    private void loadData() {
        this.shelters = repository.loadShelters();
        this.citizens = repository.loadCitizens();
        this.assignments = new ArrayList<>();
    }

    public List<Citizen> getCitizens() {
        return citizens;
    }

    public List<Shelter> getShelters() {
        return shelters;
    }

    public List<Assignment> getAssignments() {
        return assignments;
    }

    // auto allocate ตามเกณฑ์ business rules
    public void autoAssign() {
        // เคลียร์เพื่อ allocate ใหม่
        assignments.clear();

        // แยก citizen ออกเป็นกลุ่มตาม priority
        List<Citizen> highPriority = new ArrayList<>();
        List<Citizen> normalPriority = new ArrayList<>();

        for (Citizen c : citizens) {
            String type = c.getType();
            if (type != null && type.equals("กลุ่มเสี่ยง")) {
                highPriority.add(c);
            } else {
                normalPriority.add(c);
            }
        }

        assignGroup(highPriority);
        assignGroup(normalPriority);
    }

    private void assignGroup(List<Citizen> group) {
        for (Citizen c : group) {
            if (isAssigned(c.getId()))
                continue;

            for (Shelter s : shelters) {
                if (canAssign(c, s)) {
                    assignments.add(new Assignment(c.getId(), s.getId(), LocalDate.now()));
                    break;
                }
            }
        }
    }

    private boolean isAssigned(String citizenId) {
        return assignments.stream().anyMatch(a -> a.getCitizenId().equals(citizenId));
    }

    private boolean canAssign(Citizen c, Shelter s) {
        // Check Capacity
        long currentCount = assignments.stream().filter(a -> a.getShelterId().equals(s.getId())).count();
        if (currentCount >= s.getCapacity()) {
            return false;
        }

        // Check สุขภาพ
        if (c.getHealthStatus().equals("ไม่แข็งแรง") && !s.getRiskLevel().equalsIgnoreCase("Low")) {
            return false;
        }

        return true;
    }

    public long getOccupancy(String shelterId) {
        return assignments.stream().filter(a -> a.getShelterId().equals(shelterId)).count();
    }

    public Assignment getAssignment(String citizenId) {
        return assignments.stream().filter(a -> a.getCitizenId().equals(citizenId)).findFirst().orElse(null);
    }

    // ลงทะเบียนประชากรใหม่ โดยตรวจสอบ ID ซ้ำ
    public boolean addCitizen(Citizen citizen) {
        if (citizens.stream().anyMatch(c -> c.getId().equals(citizen.getId()))) {
            return false;
        }
        citizens.add(citizen);
        repository.saveCitizen(citizen);
        return true;
    }
}
