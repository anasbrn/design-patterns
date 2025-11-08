public class Context {
    Strategy strategy = new StrategyImplDefault();

    public void applyStrategy() {
        strategy.perform();
    }

    public Strategy getStrategy() {
        return strategy;
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }
}
