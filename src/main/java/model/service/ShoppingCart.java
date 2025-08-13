package model.service;

import model.Food;
import model.Discountable;



public class ShoppingCart {
    private Food[] product;

    public ShoppingCart(Food[] product){
        this.product = product;
    }

    public double getPriceWithoutDiscount(Food[] product){
        double totalPrice = 0;
        for (int i = 0; i<product.length; i++){
            totalPrice+=product[i].getPrice()*product[i].getAmount();
        }
          return totalPrice;
    }

    public double getPriceWithDiscount(Food[] product){
        double totalPrice = 0;
        for (int i = 0; i < product.length; i++)
            if (product[i].getDiscount() == 0) {
                totalPrice += product[i].getPrice() * product[i].getAmount();
            } else {
                totalPrice += product[i].getDiscount();
            }
        return totalPrice;
    }


    public double getVegetarianPriceWithoutDiscount(Food[] product) {
        double totalPrice = 0;
        for (int i = 0; i< product.length; i++){
            if (product[i].isVegetarian()) {
                totalPrice += product[i].getPrice() * product[i].getAmount();
            }
        }
        return totalPrice;
    }



}
