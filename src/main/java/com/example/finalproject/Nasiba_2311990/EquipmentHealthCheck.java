package com.example.finalproject.Nasiba_2311990;

public class EquipmentHealthCheck {

    private String unitId ;
    private String EquipmentName ;
    private double temperature ;
    private double vibrationLevel ;
    private String operationStatus ;

    public String getUnitId() {
        return unitId;
    }

    public String getEquipmentName() {
        return EquipmentName;
    }

    public double getTemperature() {
        return temperature;
    }

    public double getVibrationLevel() {
        return vibrationLevel;
    }

    public String getOperationStatus() {
        return operationStatus;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void setEquipmentName(String equipmentName) {
        EquipmentName = equipmentName;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public void setVibrationLevel(double vibrationLevel) {
        this.vibrationLevel = vibrationLevel;
    }

    public void setOperationStatus(String operationStatus) {
        this.operationStatus = operationStatus;
    }

    @Override
    public String toString() {
        return "EquipmentHealthCheck{" +
                "unitId='" + unitId + '\'' +
                ", EquipmentName='" + EquipmentName + '\'' +
                ", temperature=" + temperature +
                ", vibrationLevel=" + vibrationLevel +
                ", operationStatus='" + operationStatus + '\'' +
                '}';
    }

    public EquipmentHealthCheck(String unitId, String equipmentName, double temperature, double vibrationLevel, String operationStatus) {
        this.unitId = unitId;
        EquipmentName = equipmentName;
        this.temperature = temperature;
        this.vibrationLevel = vibrationLevel;
        this.operationStatus = operationStatus;





    }
}
