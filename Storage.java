/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.minicomputer;

/**
 *
 * @author Mtech
 */
public abstract class Storage {

    private String deviceName;
    private double totalCapacity;
    private double usedCapacity;

    public Storage(String deviceName, double totalCapacity) {

        if (totalCapacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative");
        }

        this.deviceName = deviceName;
        this.totalCapacity = totalCapacity;
        this.usedCapacity = 0;
    }

    
    public abstract void readData();

    public abstract void writeData(double amount);

  
    public void storeData(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid storage amount");
        }
        else if (amount > totalCapacity - usedCapacity) {
            System.out.println("Not enough storage space");
        }
        else {
            usedCapacity += amount;
            System.out.println("Data stored successfully");
        }
    }

    public void removeData(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid storage amount");
        }
        else if (amount > usedCapacity) {
            System.out.println("Cannot remove more data than stored");
        }
        else {
            usedCapacity -= amount;
            System.out.println("Data removed successfully");
        }
    }

    public double getAvailableCapacity() {
        return totalCapacity - usedCapacity;
    }

    public void displaySpecifications() {

        System.out.println("Storage Device: " + deviceName);
        System.out.println("Total Capacity: " + totalCapacity);
        System.out.println("Used Capacity: " + usedCapacity);
        System.out.println("Available Capacity: " + getAvailableCapacity());
    }

    public String getDeviceName() {
        return deviceName;
    }

    public double getTotalCapacity() {
        return totalCapacity;
    }

    public double getUsedCapacity() {
        return usedCapacity;
    }
}
    

