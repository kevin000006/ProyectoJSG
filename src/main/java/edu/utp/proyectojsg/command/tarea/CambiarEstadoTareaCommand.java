/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.utp.proyectojsg.command.tarea;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.repository.tarea.ITareaRepository;

/**
 *
 * @author Usuario
 */
public class CambiarEstadoTareaCommand implements ICommand{
    
    private final ITareaRepository repository;
    private final int tarea;
    private final int estado;
    private final String comentario;
     
    public CambiarEstadoTareaCommand(ITareaRepository repository, int tarea,int estado, String comentario)
    {
        this.repository = repository;
        this.tarea = tarea;
        this.estado = estado;
        this.comentario = comentario;
    }
        
    @Override
    public void execute() throws Exception {
    
        this.repository.CambiarEstadoTarea(tarea, estado, comentario);
        
    }
    
    
}
