/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.minicomputer;
import java.util.ArrayList;
/**
 *
 * @author Mtech
 */
public class Computer {
    private String computerName;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean powerOn;
    private ArrayList<Connectable> devices = new ArrayList<>();
    
    public Computer(String computerName, CPU cpu, RAM ram, Storage storage) {

        this.computerName = computerName;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.powerOn = false;
    }

    public void powerOn() {

        if (!powerOn) {
            powerOn = true;
            System.out.println("Computer is ON");
        }
        else {
            System.out.println("Computer is already ON");
        }
    }

    public void shutDown() {

        if (powerOn) {
            powerOn = false;
            System.out.println("Computer is OFF");
        }
        else {
            System.out.println("Computer is already OFF");
        }
    }

    public void displayPowerStatus() {

        if (powerOn) {
            System.out.println("Power Status: ON");
        }
        else {
            System.out.println("Power Status: OFF");
        }
    }

    public void displaySpecifications() {

        System.out.println("Computer Name: " + computerName);

        System.out.println("\nCPU Information:");
        cpu.displaySpecifications();

        System.out.println("\nRAM Information:");
        ram.displayMemoryStatus();

        System.out.println("\nStorage Information:");
        storage.displaySpecifications();

        displayPowerStatus();
    }

    public String getComputerName() {
        return computerName;
    }

    public CPU getCPU() {
        return cpu;
    }

    public RAM getRAM() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }
    
        public void connectDevice(Connectable device) {
    if (!devices.contains(device)) {
        devices.add(device);
        device.connect();
    } else {
        System.out.println("Device is already connected");
    }
}
        
        
        public void disconnectDevice(Connectable device) {
    if (devices.contains(device)) {
        device.disconnect();
        devices.remove(device);
    } else {
        System.out.println("Device is not connected");
    }
}
        
        public void displayConnectedDevices() {
    if (devices.isEmpty()) {
        System.out.println("No devices connected");
    } else {
        System.out.println("Connected Devices:");
        for (Connectable device : devices) {
            device.displayConnectionStatus();
        }
    }
}
        public void replaceCPU(CPU newCPU) {
    if (!powerOn) {
        cpu = newCPU;
        System.out.println("CPU replaced successfully");
    } else {
        System.out.println("Turn off the computer first");
    }
}

        public void replaceRAM(RAM newRAM) {
    if (!powerOn) {
        ram = newRAM;
        System.out.println("RAM replaced successfully");
    } else {
        System.out.println("Turn off the computer first");
    }
}

        public void replaceStorage(Storage newStorage) {
    if (!powerOn) {
        storage = newStorage;
        System.out.println("Storage replaced successfully");
    } else {
        System.out.println("Turn off the computer first");
    }
}
        
}
