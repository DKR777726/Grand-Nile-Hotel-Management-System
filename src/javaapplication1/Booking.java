/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author hossa
 */
public class Booking {
    private Guest guest;
    private Staff staff;
    private Room room;
    private int numberOfNights;
    private String startDate;
    private String endDate;

    public Booking(Guest guest, Staff staff, Room room, int numberOfNights, String startDate, String endDate) {
        this.setGuest(guest);
        this.setStaff(staff);
        this.setRoom(room);
        this.setNumberOfNights(numberOfNights);
        this.setStartDate(startDate);
        this.setEndDate(endDate);
    }

    public int getNumberOfNights() {
        return numberOfNights;
    }

    public void setNumberOfNights(int numberOfNights) {
        if (numberOfNights>0)
            this.numberOfNights = numberOfNights;
        else
            throw new IllegalArgumentException ("Invalid Number of Nights");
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

    public Staff getStaff() {
        return staff;
    }

    public void setStaff(Staff staff) {
        if (staff!=null)
            this.staff = staff;
        else
            throw new IllegalArgumentException ("Staff cannot be null");
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        if (room!=null)
            this.room = room;
        else
            throw new IllegalArgumentException ("Room cannot be null");
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        if (startDate.matches("[0-9]{2}/[0-9]{2}/[0-9]{4}"))
            this.startDate = startDate;
        else
            throw new IllegalArgumentException ("Invalid Strat Date : Date must be in form DD/MM/YYYY");
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        if (endDate.matches("[0-9]{2}/[0-9]{2}/[0-9]{4}"))
            this.endDate = endDate;
        else
            throw new IllegalArgumentException ("Invalid End Date : Date must be in form DD/MM/YYYY");
    }

    public void display_Details_of_Booking() {
        System.out.println("Booking Details :");
            guest.display_Details_of_Person();
            room.display_Details_of_Room();
        System.out.println("Number of Nights : "+this.getNumberOfNights());
        System.out.println("Start Date : " + this.getStartDate());
        System.out.println("End Date   : " + this.getEndDate());
        System.out.println("---------------------------------");
        System.out.println("Staff' details :");
            staff.display_Details_of_Person();
    }

}
