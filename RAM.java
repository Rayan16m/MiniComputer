/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.minicomputer;

/**
 *
 * @author Mtech
 */
public class RAM {
    private double totalCapacity;
    private double usedMemory;
    
    
    
    public RAM (double totalCapacity){
        
        if (totalCapacity <0){
              throw new IllegalArgumentException("Capacity cannot be negtive ");
        }
        
        this.totalCapacity = totalCapacity;
        this.usedMemory = 0;
    }
    
    
    
    public void allocateMemory(double amount) {

    if (amount <= 0) {
        System.out.println("Invalid memory amount");
    }
    else if (amount > totalCapacity - usedMemory) {
        System.out.println("Not enough memory");
    }
    else {
        usedMemory += amount;
        System.out.println("Memory allocated successfully");
    }
    }
    
    
    
    public void freeMemory(double amount) {

    if (amount <= 0) {
        System.out.println("Invalid memory amount");
    }
    else if (amount > usedMemory) {
        System.out.println("Cannot free more memory than used");
    }
    else {
        usedMemory -= amount;
        System.out.println("Memory freed successfully");
    }
    }
    
    
    
    public double getTotalCapacity() {
    return totalCapacity;
}

    public double getUsedmemory() {
    return usedMemory;
    }

    public double getAvailableMemory() {
    return totalCapacity - usedMemory;
    }
    
    public void displayMemoryStatus() {
    System.out.println("Total Capacity: " + totalCapacity);
    System.out.println("Used Memory: " + usedMemory);
    System.out.println("Available Memory: " + getAvailableMemory());
}
    
    
    
}