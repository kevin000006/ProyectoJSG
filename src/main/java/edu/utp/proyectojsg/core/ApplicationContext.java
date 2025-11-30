package edu.utp.proyectojsg.core;

import edu.utp.proyectojsg.models.EmpleadoModel;
import edu.utp.proyectojsg.views.dashboard;
import edu.utp.proyectojsg.views.login;


public class ApplicationContext {
    
    private EmpleadoModel usuario;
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
    
    public dashboard getDashboard()
    {
        return this.principalForm;
    }
    
    public login getLogin()
    {
        return this.login;
    }
    
}
