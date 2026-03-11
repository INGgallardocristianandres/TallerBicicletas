package co.edu.uniquindio.poo.model;

import java.util.ArrayList;
import java.util.List;

public class Bicicleta {
    private String marca;
    private String serial;
    private String color;

    private Taller ownedByTaller;
    private List<OrdenServicio> listaOrdenes;

    public Bicicleta(String marca, String serial, String color, Taller ownedByTaller) {
        this.marca = marca;
        this.serial = serial;
        this.color = color;
        this.ownedByTaller = ownedByTaller;
        this.listaOrdenes = new ArrayList<>();
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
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
        return "Bicicleta{" +
                "marca='" + marca + '\'' +
                ", serial='" + serial + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}