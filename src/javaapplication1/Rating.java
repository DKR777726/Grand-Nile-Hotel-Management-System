/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author hossa
 */
public class Rating {
    private Guest guest;
    private int rateNumber;
    private String comment;

    public Rating(Guest guest, int rateNumber, String comment) {
        this.setGuest(guest);
        this.setRateNumber(rateNumber);
        this.setComment(comment);
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        if (guest!=null)
            this.guest = guest;
        else
            throw new IllegalArgumentException ("Guest cannot be null");
    }

    public int getRateNumber() {
        return rateNumber;
    }

    public void setRateNumber(int rateNumber) {
        if (rateNumber==1||rateNumber==2||rateNumber==3||rateNumber==4||rateNumber==5)
            this.rateNumber = rateNumber;
        else
            throw new IllegalArgumentException ("Rating must be in range from 1 to 5");
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        if (comment.matches("[a-zA-Z ]+"))
            this.comment = comment;
        else
            throw new IllegalArgumentException ("Comment must contains only letters");
    }

    public void display_Details_of_Rating() {
        System.out.println("Guest's Name : " + guest.getName());
        System.out.println("Rate : " + this.getRateNumber());
        System.out.println("Guest's Comment : " + this.getComment());
    }

}
