package edu.utp.proyectojsg.core;

import edu.utp.proyectojsg.controller.CommonController;
import edu.utp.proyectojsg.controller.EquipoController;
import edu.utp.proyectojsg.controller.MaestrasControlller;
import edu.utp.proyectojsg.controller.TareaController;
import edu.utp.proyectojsg.controller.TrabajadorController;
import edu.utp.proyectojsg.repository.profesion.IProfesionRepository;


public class DependencyFactory {
    
    private static DependencyFactory instance;
    private final MaestrasControlller maestraControlller;
    private final CommonController commonController;
    private final TrabajadorController trabajadorController;
    private final EquipoController equipoController;
    private final TareaController tareaController;
    
    private DependencyFactory()
    {
        this.maestraControlller = new MaestrasControlller();
        this.commonController = new CommonController();
        this.trabajadorController = new TrabajadorController();
        this.equipoController = new EquipoController();
        this.tareaController = new TareaController();
    }
    
    public static synchronized DependencyFactory getInstance() {
        if (instance == null) {
            instance = new DependencyFactory();
        }
        return instance;
    }
    
    public MaestrasControlller getMaestraController()
    {
        return this.maestraControlller;
    }
    
    public CommonController getCommonController()
    {
        return this.commonController;
    }
    
    public TrabajadorController getTrabajadorController()
    {
        return this.trabajadorController;
    }
    
    public EquipoController getEquipoController()
    {
        return this.equipoController;
    }
    
    public TareaController getTareaController()
    {
        return this.tareaController;
    }
    
}
