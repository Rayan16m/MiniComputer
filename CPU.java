/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.minicomputer;

/**
 *
 * @author Mtech
 */
public class CPU {
    private String model;
    private int numberOfCores;
    private double clookSpeed;
    private double accumulator;
    private int programCounter;
    
   public CPU (String model , int numberOfCores , double clookSpeed){
       
       this.model= model;
       this.numberOfCores = numberOfCores;
       this.clookSpeed = clookSpeed;
       this.accumulator =0;
       this.programCounter=0;
    
}
   
public String getModel() {
    return model;
}

public int getNumberOfCores() {
    return numberOfCores;
}

public double getClockSpeed() {
    return clookSpeed;
}

public double getAccumulator() {
    return accumulator;
}

public int getProgramCounter() {
    return programCounter;
}

public void resetRegisters() {
    accumulator = 0;
    programCounter = 0;
}

public void displaySpecifications() {
    System.out.println("CPU Model: " + model);
    System.out.println("Number of Cores: " + numberOfCores);
    System.out.println("Clock Speed: " + clookSpeed + " GHz");
}

   
   
}