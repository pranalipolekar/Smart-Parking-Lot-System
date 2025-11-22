package com.parkinglot.models;

import com.parkinglot.enums.VehicleType;

public class Vehicle {
    private final String vehicleNumber;
    private final VehicleType vehicleType;

    public Vehicle(String vehicleNumber, VehicleType vehicleType) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    public VehicleType getVehicleType() {
        return vehicleType;
    }

    @Override
    public String toString(){
        return "Vehicle {" +
                "vehicleNumber : " + this.vehicleNumber +
                "vehicleType : " + this.vehicleType + "}";

    }

//    @Override
//    public String toString() {
//        return "Vehicle{" +
//                "vehicleNumber='" + vehicleNumber + '\'' +
//                ", vehicleType=" + vehicleType +
//                '}';
//    }


}
