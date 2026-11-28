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
    Storage storage = new Storage("SSD", 500);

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
      }
}
