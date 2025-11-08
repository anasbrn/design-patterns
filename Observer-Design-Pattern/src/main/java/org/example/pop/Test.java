package org.example.pop;

public class Test {
    public static void main(String[] args) {
        ObservableImpl observableImpl = new ObservableImpl();

//        ObserverImpl1 observer1 = new ObserverImpl1();
//        ObserverImpl2 observer2 = new ObserverImpl2();

        // using lambda expression instead of creating new object from Observer and override update method
        observableImpl.registerObserver(observable -> {
            if (observable instanceof ObservableImpl obs) {
                var state = obs.getState();
                System.out.println("state pop method " + state);
            }
        });

        System.out.println("==============================");
        observableImpl.setState(15);
    }
}
