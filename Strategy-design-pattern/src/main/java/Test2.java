import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        Context context = new Context();
        Scanner input = new Scanner(System.in);
        while (true) {
            Class<?> strategyClassName = null;
            System.out.println("Enter strategy name: ");
            String strategyName = input.nextLine();
            if (strategyName.equalsIgnoreCase("exit")) break;

            try {
                strategyClassName = Class.forName(strategyName);
                Strategy strategy = (Strategy) strategyClassName.newInstance();
                context.setStrategy(strategy);
                context.applyStrategy();
            } catch (ClassNotFoundException e) {
                System.out.println("Strategy not found: " + strategyClassName);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
