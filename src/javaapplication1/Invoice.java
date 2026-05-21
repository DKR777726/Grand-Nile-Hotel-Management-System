/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author hossa
 */
import java.util.ArrayList;

public class Invoice {
    private Guest guest;
    private Payment payment;
    private Booking booking;
    private ArrayList<Service> services;
    private double totalPrice;

    public Invoice(Guest guest, Payment payment, Booking booking) {
        this.guest = guest;
        this.payment = payment;
        this.booking = booking;
        this.services = new ArrayList<>();
    }

    public void addService (Service service){
        if (service!=null)
            this.services.add(service);
    }

    public double calculateFinalTotal (){
        double roomTotal = (booking.getRoom().getPrice())*(booking.getNumberOfNights());
        double serviceTotal = 0;
        for (Service s : services) {
            serviceTotal += s.totalPrice();
        }
        return roomTotal+serviceTotal;
    }

    public void printFullInvoice () {
        System.out.println("========= HOTEL INVOICE =========");
        System.out.println("Guest Name : " + guest.getName());
        System.out.println("Room Number : " + booking.getRoom().getRoomNumber());
        System.out.println("Stay Duration : " + booking.getNumberOfNights()+ " nights"+" of type "+this.booking.getRoom().getRoomType());
        System.out.println("the price of one Night : "+this.booking.getRoom().getPrice());
        System.out.println("Type of Payment : "+payment.getPaymentMethod());
        System.out.println("---------------------------------");
        System.out.println("Services Requested :");
        System.out.println();
        for (Service s : services) {
            s.display_Details_of_Service();
        }
        System.out.println("---------------------------------");
        System.out.println("Total Amount to Pay : " + this.calculateFinalTotal() + " E.P");
        System.out.println("=================================");
    }

}

