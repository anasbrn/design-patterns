package decoratorDrink;

import drinks.Drink;

public abstract class DecoratorDrink extends Drink {
    protected Drink drink;

    public DecoratorDrink(Drink drink) {
        this.drink = drink;
    }

    public abstract String getDescription();
}
