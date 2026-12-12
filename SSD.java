/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.minicomputer;

/**
 *
 * @author Mtech
 */
public class SSD extends Storage{

    public SSD(String deviceName, double totalCapacity) {
        super(deviceName, totalCapacity);
    }
    @Override
         public void readData() {
    System.out.println("Reading data from SSD - High speed...");
}

    @Override
          public void writeData(double amount) {
    System.out.println("Writing " + amount + " GB to SSD - High speed...");
    storeData(amount);
    }
}
