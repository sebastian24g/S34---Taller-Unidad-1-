package org.example.modelos;

public class EmpleadoNoEncontradoException  extends  RuntimeException{
    public EmpleadoNoEncontradoException(String mensaje){
        super(mensaje);
    }
}
