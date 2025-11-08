package drinks;

public class Coffee extends Drink {
    public Coffee() {
        description = "Coffee";
    }

    @Override
    public double count() {
        return 12;
    }
}
