package org.example.modelos;

public class Empresa {

    private  String nit;
    private  String nombre;
    private  String direccion;
    private  String ciudad;
    private  int telefono;



    public Empresa(String nit, int telefono,
                   String ciudad, String direccion, String nombre) {
        this.nit = nit;
        this.telefono = telefono;
        this.ciudad = ciudad;
        this.direccion = direccion;
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Empresa{" +
                "Nit='" + nit + '\'' +
                ", Direccion='" + direccion + '\'' +
                ", Ciudad='" + ciudad + '\'' +
                ", Telefono=" + telefono +
                '}';
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
