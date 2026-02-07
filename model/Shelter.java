package model;

public class Shelter {
    private String id;
    private String name;
    private int capacity;
    private String riskLevel; // ระดับความเสี่ยง: "Low", "Medium", "High"

    public Shelter(String id, String name, int capacity, String riskLevel) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.riskLevel = riskLevel;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    @Override
    public String toString() {
        return name + " (" + riskLevel + ")";
    }
}
