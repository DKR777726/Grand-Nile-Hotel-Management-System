/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author hossa
 */
public class Staff extends Person {
    private int employeeId;
    private double salary;
    private String role;
    private String shift;
    private String hireDate;

    public Staff(int employeeId, double salary, String role, String shift, String hireDate, String name, String phoneNumber, String email, String national_Id_Number, String address, String religion, int age, String gender, String maritalStatus) {
        super(name, phoneNumber, email, national_Id_Number, address, religion, age, gender, maritalStatus);
        this.setEmployeeId(employeeId);
        this.setSalary(salary);
        this.setRole(role);
        this.setShift(shift);
        this.setHireDate(hireDate);
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
    if (employeeId > 0)
        this.employeeId = employeeId;
    else
        throw new IllegalArgumentException("Employee ID must be positive");
}

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary>0)
            this.salary = salary;
        else
            throw new IllegalArgumentException ("Invalid Salary : salary must be in positive");
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        if (shift.equalsIgnoreCase("morning")||shift.equalsIgnoreCase("evening"))
            this.shift = shift;
        else
            throw new IllegalArgumentException ("Invalid Input : shift must be either 'morning' or 'evening'");
    }

    public String getHireDate() {
        return hireDate;
    }

    public void setHireDate(String hireDate) {
        if (hireDate.matches("[0-9]{2}/[0-9]{2}/[0-9]{4}"))
            this.hireDate = hireDate;
        else
            throw new IllegalArgumentException ("Invalid Date : Date must be in form DD/MM/YYYY");
    }
    @Override
    public void display_Details_of_Person (){
        System.out.println("Staff's Name : " + this.getName());
        System.out.println("Staff's Age : " + this.getAge());
        System.out.println("Staff's Gender : " + this.getGender());
        System.out.println("Staff's Phone Number : " + this.getPhoneNumber());
        System.out.println("Staff's National ID Number : " + this.getNational_Id_Number());
        System.out.println("Staff's Address : " + this.getAddress());
        System.out.println("Staff's ID : " + this.getEmployeeId());
        System.out.println("Staff's Role : " + this.getRole());
        System.out.println("Staff's Shift : " + this.getShift());
        System.out.println("Staff's Salary : " + this.getSalary());
        System.out.println("Staff's Hire Date : " + this.getHireDate());
        System.out.println("Staff's Email : " + this.getEmail());
        System.out.println("Staff's Religion : " + this.getReligion());
        System.out.println("Staff's Marital Status : " + this.getMaritalStatus());
    }
    
}
