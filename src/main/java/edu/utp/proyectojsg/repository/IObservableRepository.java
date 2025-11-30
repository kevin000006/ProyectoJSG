package edu.utp.proyectojsg.repository;


public interface IObservableRepository<T> {
     void addObserver(IDataObserver observer);

    void removeObserver(IDataObserver observer);
}
