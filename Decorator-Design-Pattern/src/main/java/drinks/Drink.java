package drinks;

public abstract class Drink {
    protected String description;

    public abstract double count();

    public String getDescription() {
        return description;
    }
}
