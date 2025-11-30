package edu.utp.proyectojsg.command;


public interface IQueryResultCommand<T> extends ICommand {
     T getResult();
}
