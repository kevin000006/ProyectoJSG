package edu.utp.proyectojsg.repository;

import java.util.ArrayList;
import java.util.List;


public class ObservableRepository {
    private List<IDataObserver> observers = new ArrayList<>();
    
    public void addObserver(IDataObserver observer) {
        if (!observers.contains(observer)) { // Evita duplicados
            observers.add(observer);
            System.out.println("Observer " + observer.getClass().getSimpleName() + " añadido.");
        }
    }

    public void removeObserver(IDataObserver observer) {
        observers.remove(observer);
        System.out.println("Observer " + observer.getClass().getSimpleName() + " eliminado.");
    }

    protected void notifyObservers() {
        System.out.println("Notificando observadores...");
        for (IDataObserver observer : observers) {
            observer.update(); // Llama al método update en cada observador
        }
    }
}
