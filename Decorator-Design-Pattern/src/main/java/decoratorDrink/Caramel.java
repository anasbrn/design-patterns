package decoratorDrink;

import drinks.Drink;

public class Caramel extends DecoratorDrink {
    public Caramel(Drink drink) {
        super(drink);
    }

    @Override
    public String getDescription() {
        return drink.getDescription() + " Caramel";
    }

    @Override
    public double count() {
        return 3 + drink.count();
    }
}
