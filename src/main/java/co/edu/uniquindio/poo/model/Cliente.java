package co.edu.uniquindio.poo.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nombre;
    private String identificacion;
    private String telefono;
    private int numeroBicicletas;

    private Taller ownedByTaller;
    private List<Bicicleta> listaBicicletas;
    private List<OrdenServicio> listaOrdenesServicio;

    public Cliente(String nombre, String identificacion, String telefono, int numeroBicicletas, Taller ownedByTaller) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.telefono = telefono;
        this.numeroBicicletas = numeroBicicletas;
        this.ownedByTaller = ownedByTaller;
        this.listaBicicletas = new ArrayList<>();
        this.listaOrdenesServicio = new ArrayList<>();
    }

    public Cliente(String nombre, String identificacion) {
        this.nombre = nombre;
        this.identificacion = identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getNumeroBicicletas() {
        return numeroBicicletas;
    }

    public void setNumeroBicicletas(int numeroBicicletas) {
        this.numeroBicicletas = numeroBicicletas;
    }

    public Taller getOwnedByTaller() {
        return ownedByTaller;
    }

    public void setOwnedByTaller(Taller ownedByTaller) {
        this.ownedByTaller = ownedByTaller;
    }

    public List<Bicicleta> getListaBicicletas() {
        return listaBicicletas;
    }

    public void setListaBicicletas(List<Bicicleta> listaBicicletas) {
        this.listaBicicletas = listaBicicletas;
    }

    public List<OrdenServicio> getListaOrdenesServicio() {
        return listaOrdenesServicio;
    }

    public void setListaOrdenesServicio(List<OrdenServicio> listaOrdenesServicio) {
        this.listaOrdenesServicio = listaOrdenesServicio;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + nombre + '\'' +
                ", identificacion='" + identificacion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", numeroBicicletas=" + numeroBicicletas +
                ", listaBicicletas=" + listaBicicletas +
                ", listaOrdenesServicio=" + listaOrdenesServicio +
                '}';
    }
}
