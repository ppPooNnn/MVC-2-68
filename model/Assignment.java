package model;

import java.time.LocalDate;

public class Assignment {
    private String citizenId;
    private String shelterId;
    private LocalDate assignmentDate;

    public Assignment(String citizenId, String shelterId, LocalDate assignmentDate) {
        this.citizenId = citizenId;
        this.shelterId = shelterId;
        this.assignmentDate = assignmentDate;
    }

    public String getCitizenId() {
        return citizenId;
    }

    public String getShelterId() {
        return shelterId;
    }

    public LocalDate getAssignmentDate() {
        return assignmentDate;
    }
}
