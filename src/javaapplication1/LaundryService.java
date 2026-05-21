/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author hossa
 */
public class LaundryService extends Service {
        private int itemCount;

    public LaundryService(int itemCount, String serviceName, double basePrice) {
        super(serviceName, basePrice);
        this.setItemCount(itemCount);
    }

    public int getItemCount() {
        return itemCount;
    }

    public void setItemCount(int itemCount) {
        if (itemCount>=0)
            this.itemCount = itemCount;
        else
            throw new IllegalArgumentException ("Invalid Count : it must be more than or equal to zero");
    }

    @Override
    public double totalPrice (){
        double t_p = this.getBasePrice()*this.getItemCount();
        return t_p;
    }

    @Override
    public void display_Details_of_Service (){
        System.out.println("Service Name : "+this.getServiceName());
        System.out.println("the Base Price of the Service : "+this.getBasePrice());
        System.out.println("Item Count : "+this.getItemCount());
        System.out.println("Total Price of the Service : "+this.totalPrice());
        System.out.println("-------------------------------");
    }
}
