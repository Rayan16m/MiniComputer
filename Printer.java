/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.minicomputer;

/**
 *
 * @author Mtech
 */
public class Printer implements Connectable{
    
    private boolean connected = false;
    
   @Override
        public void connect() {
    connected = true;
    System.out.println("Printer connected");
}

    @Override
        public void disconnect() {
    connected = false;
    System.out.println("Printer disconnected");
}

    @Override
        public void displayConnectionStatus() {
    System.out.println("Printer connection status: " + connected);
}
    
}
