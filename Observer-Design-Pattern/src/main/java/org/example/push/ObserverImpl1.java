package org.example.push;

public class ObserverImpl1 implements Observer {
    @Override
    public void update(int state) {
        System.out.println("Sum " + state + " + 50 from observerImpl1: " + Integer.sum(state, 50));
    }
}
