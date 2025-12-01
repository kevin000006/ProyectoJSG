package edu.utp.proyectojsg.repository.equipo;

import edu.utp.proyectojsg.models.EmpeladoInEquipoModel;
import edu.utp.proyectojsg.models.EquipoModel;
import edu.utp.proyectojsg.repository.IObservableRepository;
import edu.utp.proyectojsg.repository.IRepository;
import java.util.List;


public interface IEquipoRepository extends IRepository<EquipoModel, Integer>,IObservableRepository<EquipoModel>{
 
    void AsignarColaborador(int equipo, String colaborado) throws Exception;
    void RemoverColaborador(int equipo, String colaborado) throws Exception;
    
     void AsignarTarea(int equipo, int tarea) throws Exception;
     void RemoverTarea(int equipo, int tarea) throws Exception;
     
     List<EmpeladoInEquipoModel> EmpleadosXEquipo(int equipo)throws Exception;
     void AsignarResponsableTarea(int equipo, int tarea, String responsable) throws Exception;
     
     
}
