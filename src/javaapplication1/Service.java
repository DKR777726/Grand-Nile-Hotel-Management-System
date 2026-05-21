/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author hossa
 */
    public abstract class Service {
    protected String serviceName;
    protected double basePrice;

    public Service(String serviceName, double basePrice) {
        this.setServiceName(serviceName);
        this.setBasePrice(basePrice);
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        if (serviceName.matches("[a-zA-Z ]+"))
            this.serviceName = serviceName;
        else
            throw new IllegalArgumentException ("Invalid Name : it must contains letters only");
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice>0)
            this.basePrice = basePrice;
        else
            throw new IllegalArgumentException ("Invalid Price : it must be in positive");
    }

    public abstract void display_Details_of_Service ();
    public abstract double totalPrice ();
}


