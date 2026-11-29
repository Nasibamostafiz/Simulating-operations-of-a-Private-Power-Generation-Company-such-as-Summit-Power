package com.example.rafia_2311072;

import java.io.Serializable;

public class PlantManager implements Serializable {
    private final int managerID;
    private String name;
    private String department;

    public PlantManager(int managerID, String name, String department) {
        this.managerID = managerID;
        this.name = name;
        this.department = department;
    }

    public int getManagerID() {
        return managerID;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "PlantManager{" +
                "managerID=" + managerID +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}
