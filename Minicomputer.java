/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.minicomputer;

/**
 *
 * @author Mtech
 */
public class Minicomputer {

    public static void main(String[] args) {
      CPU cpu = new CPU("Intel", 4, 3.2);
    RAM ram = new RAM(16);
    Storage storage = new SSD("SSD", 500);
    Computer computer = new Computer("My Computer", cpu, ram, storage);
    storage.readData();
    storage.writeData(50);
    computer.powerOn();
    computer.shutDown();
    //computer.shutDown();
    Printer printer = new Printer();
    Keyboard keyboard = new Keyboard();
    computer.connectDevice(keyboard);
    computer.displayConnectedDevices();
    computer.connectDevice(printer);
    computer.displayConnectedDevices();
    computer.disconnectDevice(printer);
    computer.displayConnectedDevices();

    System.out.println(" Storage Information ");
    storage.displaySpecifications();

    System.out.println(" Store Data ");
    storage.storeData(100);
    storage.displaySpecifications();

    System.out.println(" Remove Data ");
    storage.removeData(20);
    storage.displaySpecifications();
    System.out.println(" CPU Information ");
    cpu.displaySpecifications();

    System.out.println("RAM Information ");
    ram.displayMemoryStatus();

    System.out.println(" Memory Allocation ");
    ram.allocateMemory(4);

    ram.displayMemoryStatus();
    
    System.out.println("Memory Free ");
    ram.freeMemory(2);

    ram.displayMemoryStatus();
    CPU newCPU = new CPU("Intel i7", 8, 4.0);
    computer.replaceCPU(newCPU);
    
    
    RAM newRAM = new RAM(32);
    computer.replaceRAM(newRAM);
    
    Storage newStorage = new SSD("New SSD", 1000);
    computer.replaceStorage(newStorage);
    computer.displaySpecifications();
    computer.powerOn();
    computer.replaceCPU(newCPU);
    System.out.println("\n--- Testing HDD & Second Computer ---");
    Storage hdd = new HDD("HDD", 1000);
    hdd.readData();
    hdd.writeData(50);
    Computer secondComputer = new Computer("Office PC", new CPU("AMD Ryzen 5", 6, 3.6), new RAM(8), hdd);
      }
   
    
    
   
}
