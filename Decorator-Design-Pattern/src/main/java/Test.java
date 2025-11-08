import decoratorDrink.Caramel;
import decoratorDrink.Chocolat;
import drinks.Coffee;
import drinks.Drink;

public class Test {
    public static void main(String[] args) {
        // New coffee
        Drink drink = new Coffee();
        System.out.println(drink.getDescription());
        System.out.println(drink.count());

        System.out.println("==================");

        // Add chocolat to coffee
        drink = new Chocolat(drink);
        System.out.println(drink.getDescription());
        System.out.println(drink.count());

        System.out.println("==================");

        // Add caramel to coffee chocolat
        drink = new Caramel(drink);
        System.out.println(drink.getDescription());
        System.out.println(drink.count());
    }
}
