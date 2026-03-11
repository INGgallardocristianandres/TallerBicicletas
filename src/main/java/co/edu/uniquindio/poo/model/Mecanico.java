package co.edu.uniquindio.poo.model;

import java.util.ArrayList;
import java.util.List;

public class Mecanico {
    private String nombre;
    private String telefono;
    private String sueldo;

    private Taller ownedByTaller;
    private List<OrdenServicio> listaOrdenes;

    public Mecanico(String nombre, String telefono, String sueldo, Taller ownedByTaller) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.sueldo = sueldo;
        this.ownedByTaller = ownedByTaller;
        this.listaOrdenes = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getSueldo() {
        return sueldo;
    }

    public void setSueldo(String sueldo) {
        this.sueldo = sueldo;
    }

    public Taller getOwnedByTaller() {
        return ownedByTaller;
    }

    public void setOwnedByTaller(Taller ownedByTaller) {
        this.ownedByTaller = ownedByTaller;
    }

    public List<OrdenServicio> getListaOrdenes() {
        return listaOrdenes;
    }

    public void setListaOrdenes(List<OrdenServicio> listaOrdenes) {
        this.listaOrdenes = listaOrdenes;
    }

    @Override
    public String toString() {
        return "Mecanico{" +
                "nombre='" + nombre + '\'' +
                ", telefono='" + telefono + '\'' +
                ", sueldo='" + sueldo + '\'' +
                ", ownedByTaller=" + ownedByTaller +
                ", listaOrdenes=" + listaOrdenes +
                '}';
    }
}
