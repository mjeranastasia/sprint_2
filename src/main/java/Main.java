import model.Apple;
import model.Meat;
import model.Food;
import model.service.ShoppingCart;
import model.constants.Colour;

public class Main {
    public static void main(String[] args) {
        Food[] product = new Food[] {
                new Meat(5, 100.0),
                new Apple(10, 50.0, Colour.RED),
                new Apple(8, 60.0, Colour.GREEN)
        };

        ShoppingCart cart = new ShoppingCart(product);

        System.out.println("Общая сумма товара товара без скидки: " + cart.getPriceWithoutDiscount(product)+ "руб.");
        System.out.println("Общая сумма товара со скидкой: " + cart.getPriceWithDiscount(product) + "руб.");
        System.out.println("Сумма всех вегетарианских продуктов без скидки: " + cart.getVegetarianPriceWithoutDiscount(product) + "руб.");
    }
}