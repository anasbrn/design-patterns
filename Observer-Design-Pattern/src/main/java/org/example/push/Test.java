package org.example.push;

public class Test {
    public static void main(String[] args) {
        ObservableImpl observableImpl = new ObservableImpl();

        ObserverImpl1 observer1 = new ObserverImpl1();
        ObserverImpl2 observer2 = new ObserverImpl2();

//        observableImpl.registerObserver(observer1);
//        observableImpl.registerObserver(observer2);
        // using lambda expression instead of creating new object from Observer and override update method
        observableImpl.registerObserver(state ->  System.out.println("state : " + state));

        System.out.println("==============================");
        observableImpl.setState(15);
    }
}
