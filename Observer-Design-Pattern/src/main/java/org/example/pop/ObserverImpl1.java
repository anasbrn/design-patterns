package org.example.pop;

public class ObserverImpl1 implements Observer {
    
    @Override
    public void update(Observable observable) {
        int state = ((ObservableImpl)observable).getState();
        System.out.println("ObserverImpl1 update pop method" + state);
    }
}
