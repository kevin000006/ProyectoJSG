package edu.utp.proyectojsg.core;

import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.EmpleadoModel;
import edu.utp.proyectojsg.models.EquipoModel;
import edu.utp.proyectojsg.views.dashboard;
import edu.utp.proyectojsg.views.login;
import java.util.List;


public class ApplicationContext {
    
    private EmpleadoModel usuario;
    private ComboListItem equipo;
    private List<ComboListItem> equipos;
    private static ApplicationContext instance;
    private dashboard principalForm;
    private login login;
    
     
    private ApplicationContext() {

    }
     
    public static synchronized ApplicationContext getInstance() {
        if (instance == null) {
            instance = new ApplicationContext();
        }
        return instance;
    }
           
    public void setDashboardInstance(dashboard form)
    {
        this.principalForm = form;
    }
    
    public void setLogin(login _login)
    {
        this.login = _login;
    }
    
    public void setUsuarioSesion(EmpleadoModel _usuario)
    {
        this.usuario = _usuario;
    }
    
    public EmpleadoModel getSesion()
    {
        return this.usuario;
    }

    public ComboListItem getEquipoContext() {
        return equipo;
    }

    public void setEquipoContext(ComboListItem equipo) {
        this.equipo = equipo;
    }

    public List<ComboListItem> getMisEquipos() {
        return equipos;
    }

    public void setMisEquipos(List<ComboListItem> equipos) {
        this.equipos = equipos;
    }
    
    
    
    
    
    public dashboard getDashboard()
    {
        return this.principalForm;
    }
    
    public login getLogin()
    {
        return this.login;
    }
    
}
