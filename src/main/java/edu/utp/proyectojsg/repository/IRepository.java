package edu.utp.proyectojsg.repository;

import edu.utp.proyectojsg.core.ResponsePaginador;
import java.util.List;


public interface IRepository<T, ID>{
    
     void add(T entity) throws Exception; // Guarda una nueva entidad (en el repositorio)
    
    T getById(ID id); // Obtiene una entidad por su ID
    
    List<T> getAll(String filters); // Recupera todas las entidades
    
    void update(T entity)throws Exception;  // Actualiza una entidad existente
    
    void delete(ID id)throws Exception; // Elimina una entidad por su ID
    
    ResponsePaginador<T> findAllPagination(String filter, int page, int pageItems) throws Exception; 
}
