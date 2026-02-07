package model;

import java.time.LocalDate;

public class Citizen {
    private String id; // รหัส
    private String name; // ชื่อ-นามสกุล
    private int age; // อายุ
    private String healthStatus; // สภาวะสุขภาพ: "ปกติ", "ไม่แข็งแรง"
    private LocalDate registrationDate;
    private String type; // ประเภทประชากร: "ทั่วไป", "กลุ่มเสี่ยง", "VIP"

    public Citizen(String id, String name, int age, String healthStatus, LocalDate registrationDate, String type) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.healthStatus = healthStatus;
        this.registrationDate = registrationDate;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getHealthStatus() {
        return healthStatus;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public String getType() {
        return type;
    }
}
