package model;

import model.constants.Discount;
import model.constants.Colour;


public class Apple extends Food implements Discountable {
    private String colour;

    public Apple(int amount, double price, String colour){
        this.amount = amount;
        this.price = price;
        this.isVegetarian = true;
        this.colour = colour;
    }
    @Override
    public double getDiscount(){
        if(colour.equals(Colour.RED)){
            return price * amount * (1 - Discount.RED_APPLE_DISCOUNT);
        } else {
        return 0;}
    }


}
