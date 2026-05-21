/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;

import javax.swing.SwingUtilities;


public class javaapplication1 {

    public static void main(String[] args) {
        System.out.println("Starting Grand Nile Hotel Management System...");
        
        SwingUtilities.invokeLater(new Runnable() {
        
        @Override
        public void run(){
        
        new HotelGUI();
        
                }
        });
    }
}

