/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author hossa
 */
public abstract class Person {
    protected String name;
    protected String phoneNumber;
    protected String email;
    protected String national_Id_Number;
    protected String address;
    protected String religion;
    protected int age;
    protected String gender;
    protected String maritalStatus;

    public Person(String name, String phoneNumber, String email, String national_Id_Number, String address, String religion, int age, String gender, String maritalStatus) {
        this.name=name;
        this.setName(name);
        this.setPhoneNumber(phoneNumber);
        this.setEmail(email);
        this.setNational_Id_Number(national_Id_Number);
        this.setAddress(address);
        this.setReligion(religion);
        this.setAge(age);
        this.setGender(gender);
        this.setMaritalStatus(maritalStatus);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name.matches("[a-zA-Z ]+"))
            this.name = name;
        else
            throw new IllegalArgumentException ("Invalid Name : name must contains only letters");
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber.matches("[0-9]{11}"))
            this.phoneNumber = phoneNumber;
        else
            throw new IllegalArgumentException ("Invalid Phone Number");
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
   
        if (email.matches("^[A-Za-z0-9+_.-]+@(.+)$"))
            this.email = email;
        else
            throw new IllegalArgumentException ("Invalid Email");
    }

    public String getNational_Id_Number() {
        return national_Id_Number;
    }

    public void setNational_Id_Number(String national_Id_Number) {
        if (national_Id_Number.matches("[0-9]{14}"))
            this.national_Id_Number = national_Id_Number;
        else
            throw new IllegalArgumentException ("Invalid National Id Number");
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address.matches("[a-zA-Z0-9, ]+"))
            this.address = address;
        else
            throw new IllegalArgumentException ("Invalid Address");
    }

    public String getReligion() {
        return religion;
    }

    public void setReligion(String religion) {
        this.religion = religion;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age>0)
            this.age = age;
        else
            throw new IllegalArgumentException ("Invalid Age : age must be in positive");
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        if (gender.equalsIgnoreCase("male")||gender.equalsIgnoreCase("female"))
            this.gender = gender;
        else
            throw new IllegalArgumentException ("Invalid Gender : it must be either (Male - Female)");
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(String maritalStatus) {
        if (maritalStatus.equalsIgnoreCase("single")||maritalStatus.equalsIgnoreCase("married")||maritalStatus.equalsIgnoreCase("engaged")||maritalStatus.equalsIgnoreCase("divorced")||maritalStatus.equalsIgnoreCase("widowed"))
            this.maritalStatus = maritalStatus;
        else
            throw new IllegalArgumentException ("Invalid Marital Status");
    }
    public abstract void display_Details_of_Person ();
    
}

