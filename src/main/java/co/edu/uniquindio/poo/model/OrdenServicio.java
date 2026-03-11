package co.edu.uniquindio.poo.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdenServicio {
    private String codigo;
    private String descripcion;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private double costo;

    public Enum EstadoOrden;

    private Taller ownedByTaller;

    private List<Repuesto> listaRepuestos;
    private List<Tarea> listaTareas;
    private List<Bicicleta> listaBicicletas;
    private List<Mecanico> listaMecanicos;

    public OrdenServicio(String codigo, String descripcion, LocalDate fechaEntrada, LocalDate fechaSalida, double costo, Enum estadoOrden, Taller ownedByTaller) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.costo = costo;
        EstadoOrden = estadoOrden;
        this.ownedByTaller = ownedByTaller;
        this.listaRepuestos = new ArrayList<>();
        this.listaTareas = new ArrayList<>();
        this.listaBicicletas = new ArrayList<>();
        this.listaMecanicos = new ArrayList<>();
    }

    public OrdenServicio(String codigo, String descripcion, double costoBase, Taller taller) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.costo = costo;

    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public Enum getEstadoOrden() {
        return EstadoOrden;
    }

    public void setEstadoOrden(Enum estadoOrden) {
        EstadoOrden = estadoOrden;
    }

    public Taller getOwnedByTaller() {
        return ownedByTaller;
    }

    public void setOwnedByTaller(Taller ownedByTaller) {
        this.ownedByTaller = ownedByTaller;
    }

    public List<Repuesto> getListaRepuestos() {
        return listaRepuestos;
    }

    public void setListaRepuestos(List<Repuesto> listaRepuestos) {
        this.listaRepuestos = listaRepuestos;
    }

    public List<Tarea> getListaTareas() {
        return listaTareas;
    }

    public void setListaTareas(List<Tarea> listaTareas) {
        this.listaTareas = listaTareas;
    }

    public List<Bicicleta> getListaBicicletas() {
        return listaBicicletas;
    }

    public void setListaBicicletas(List<Bicicleta> listaBicicletas) {
        this.listaBicicletas = listaBicicletas;
    }
    public double calcularCostoTotal() {
        double totalRepuestos = 0;
        double totalTareas = 0;
        for (Repuesto repuesto : listaRepuestos) {
            totalRepuestos += repuesto.getCosto();
        }
        for (Tarea tarea : listaTareas) {
            totalTareas += tarea.getCosto();
        }

        return this.costo + totalRepuestos + totalTareas;
    }

    public List<Mecanico> getListaMecanicos() {
        return listaMecanicos;
    }

    public void setListaMecanicos(List<Mecanico> listaMecanicos) {
        this.listaMecanicos = listaMecanicos;
    }

    @Override
    public String toString() {
        return "OrdenServicio{" +
                "codigo='" + codigo + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", fechaEntrada=" + fechaEntrada +
                ", fechaSalida=" + fechaSalida +
                ", costo=" + costo +
                ", EstadoOrden=" + EstadoOrden +
                ", ownedByTaller=" + ownedByTaller +
                ", listaRepuestos=" + listaRepuestos +
                ", listaTareas=" + listaTareas +
                ", listaBicicletas=" + listaBicicletas +
                ", listaMecanicos=" + listaMecanicos +
                '}';
    }

}
