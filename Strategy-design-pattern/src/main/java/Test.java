public class Test {
    public static void main(String[] args) {
        Context context = new Context();

        context.applyStrategy();
        System.out.println("=======================");

        context.setStrategy(new StrategyImpl1());
        context.applyStrategy();

        System.out.println("=======================");

        context.setStrategy(new StrategyImpl2());
        context.applyStrategy();


        System.out.println("=======================");
        // use lambda expression
        context.setStrategy(() -> {
            System.out.println("apply strategy x");
        });
        context.applyStrategy();
    }
}
