/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.minicomputer;

/**
 *
 * @author Mtech
 */
public class HDD extends Storage{

    public HDD(String deviceName, double totalCapacity) {
        super(deviceName, totalCapacity);
    }
  

    @Override
    public void readData() {
        System.out.println("Reading data from HDD");
    }

    @Override
    public void writeData(double amount) {
        System.out.println("Writing " + amount + " GB to HDD");
        storeData(amount);
    }
}
    

