package edu.utp.proyectojsg.dao;

import edu.utp.proyectojsg.core.ResponsePaginador;
import java.sql.SQLException;
import java.util.List;


public interface IGenericDAO<T, ID>  {
    
    void save(T entity) throws SQLException; // Guarda una nueva entidad
    
    T findById(ID id) throws SQLException; // Busca una entidad por su ID
    
    List<T> findAll(String filter) throws SQLException; // Recupera todas las entidades
    
    void update(T entity) throws SQLException; // Actualiza una entidad existente
    
    void delete(ID id) throws SQLException; // Elimina una entidad por su ID
    
    ResponsePaginador<T> findAllPagination(String filter, int page, int pageItems) throws SQLException; 
    
}
