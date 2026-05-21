/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author hossa
 */
public class Payment {
    private Booking booking;
    private String paymentMethod;

    public Payment(Booking booking, String paymentMethod) {
        this.setBooking(booking);
        this.setPaymentMethod(paymentMethod);
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        if (booking!=null)
            this.booking = booking;
        else
            throw new IllegalArgumentException ("Booking cannot be null");
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod.equalsIgnoreCase("cash")||paymentMethod.equalsIgnoreCase("visa")||paymentMethod.equalsIgnoreCase("credit card"))
            this.paymentMethod = paymentMethod;
        else
            throw new IllegalArgumentException ("Invalid Method : use (Visa   or   Cash   or   Credit Card)");
    }
}
