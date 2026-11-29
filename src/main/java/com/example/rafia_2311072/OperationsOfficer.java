package com.example.rafia_2311072;

import java.io.Serializable;

public class OperationsOfficer implements Serializable {
    private final int officerID;
    private String name;
    private String shift;

    public OperationsOfficer(int officerID, String name, String shift) {
        this.officerID = officerID;
        this.name = name;
        this.shift = shift;
    }

    public int getOfficerID() {
        return officerID;
    }

    public String getName() {
        return name;
    }

    public String getShift() {
        return shift;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    @Override
    public String toString() {
        return "OperationsOfficer{" +
                "officerID=" + officerID +
                ", name='" + name + '\'' +
                ", shift='" + shift + '\'' +
                '}';
    }
}
