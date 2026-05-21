/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author hossa
 */
public class FoodService extends Service {
    private int numberOfMeals;
    private String mealType;

    public FoodService(int numberOfMeals, String mealType, String serviceName, double basePrice) {
        super(serviceName, basePrice);
        this.setNumberOfMeals(numberOfMeals);
        this.setMealType(mealType);
    }

    public int getNumberOfMeals() {
        return numberOfMeals;
    }

    public void setNumberOfMeals(int numberOfMeals) {
        if (numberOfMeals>=0)
            this.numberOfMeals = numberOfMeals;
        else
            throw new IllegalArgumentException ("Invalid Nummber of Meals : it must be more than or equal to zero");
    }

    public String getMealType() {
        return mealType;
    }

    public void setMealType(String mealType) {
        if (mealType.equalsIgnoreCase("breakfast")||mealType.equalsIgnoreCase("lunch")||mealType.equalsIgnoreCase("dinner"))
            this.mealType = mealType;
        else
            throw new IllegalArgumentException ("Invalid Type of Meal : it must be either (Breakfast   or   Lunch   or   Dinner)");
    }

    @Override
    public double totalPrice (){
        double t_p = this.getBasePrice()*this.getNumberOfMeals();
        return t_p;
    }

    @Override
    public void display_Details_of_Service (){
        System.out.println("Service Name : "+this.getServiceName());
        System.out.println("the Base Price of the Service : "+this.getBasePrice());
        System.out.println("Type of Meal : "+this.getMealType());
        System.out.println("Number of Meals : "+this.getNumberOfMeals());
        System.out.println("Total Price of the Service : "+this.totalPrice());
        System.out.println("-------------------------------");
    }
}
