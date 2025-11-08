package decoratorDrink;

import drinks.Drink;

public class Chocolat extends DecoratorDrink {
    public Chocolat(Drink drink) {
        super(drink);
    }

    @Override
    public String getDescription() {
        return drink.getDescription() + " Chocolat";
    }

    @Override
    public double count() {
        return 2 + drink.count();
    }
}
