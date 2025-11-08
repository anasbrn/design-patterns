package org.example.push;

public class ObserverImpl2 implements Observer {
    @Override
    public void update(int state) {
        System.out.println("Multiplication of " + state + " and 2 from ObserverImpl2: " + state * 2);
    }
}
