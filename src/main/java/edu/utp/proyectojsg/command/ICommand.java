package edu.utp.proyectojsg.command;

public interface ICommand {
    /**
     * Ejecuta la operación encapsulada por el comando.
     * @throws Exception Si ocurre un error durante la ejecución del comando.
     * Se pueden crear excepciones de negocio más específicas.
     */
    void execute() throws Exception;
}
