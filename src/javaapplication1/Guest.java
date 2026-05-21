/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author hossa
 */
public class Guest extends Person {
    private int guestId;

    public Guest(int guestId, String name, String phoneNumber, String email, String national_Id_Number
            , String address, String religion, int age, String gender, String maritalStatus)
    {
        super(name, phoneNumber, email, national_Id_Number, address, religion, age, gender, maritalStatus);
        this.setGuestID(guestId);
    }

    public int getGuestID() {
        return guestId;
    }

    public void setGuestID(int guestId) {
        if(guestId>0)
            this.guestId = guestId;
        else
            throw new IllegalArgumentException ("Invalid Guest Id : it must be in positive");
    }
    @Override
    public void display_Details_of_Person (){
        System.out.println("-----------------------------------------");
        System.out.println("Guest's Name : " + this.getName());
        System.out.println("Guest's Age : " + this.getAge());
        System.out.println("Guest's Gender : " + this.getGender());
        System.out.println("Guest's Phone Number : " + this.getPhoneNumber());
        System.out.println("Guest's National ID Number : " + this.getNational_Id_Number());
        System.out.println("Guest's Address : " + this.getAddress());
        System.out.println("Guest's Email : " + this.getEmail());
        System.out.println("Guest's ID : " + this.getGuestID());
        System.out.println("Guest's Religion : " + this.getReligion());
        System.out.println("Guest's Marital Status : " + this.getMaritalStatus());
        System.out.println("-----------------------------------------");
    }
}
    
