package org.example.pop;

public class ObserverImpl2 implements Observer {
    @Override
    public void update(Observable observable) {
        int state = ((ObservableImpl) observable).getState();
        System.out.println("ObserverImpl2 update pop method " + state);
    }
}
