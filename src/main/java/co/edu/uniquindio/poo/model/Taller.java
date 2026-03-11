package co.edu.uniquindio.poo.model;

import java.util.ArrayList;
import java.util.List;

public class Taller {
    private String nombre;
    private String direccion;

    private List<Cliente> listaClientes;
    private List<Bicicleta> listaBicicletas;
    private ArrayList<Mecanico> listaMecanicos;
    private ArrayList<OrdenServicio> listaOrdenesServicio;
    private ArrayList<Repuesto> listaRepuestos;

    public Taller(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;

        listaClientes = new ArrayList<>();
        listaBicicletas = new ArrayList<>();
        listaMecanicos = new ArrayList<>();
        listaOrdenesServicio = new ArrayList<>();
        listaRepuestos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<Cliente> getListaClientes() {
        return listaClientes;
    }

    public void setListaClientes(List<Cliente> listaClientes) {
        this.listaClientes = listaClientes;
    }

    public List<Bicicleta> getListaBicicletas() {
        return listaBicicletas;
    }

    public void setListaBicicletas(List<Bicicleta> listaBicicletas) {
        this.listaBicicletas = listaBicicletas;
    }

    public ArrayList<Mecanico> getListaMecanicos() {
        return listaMecanicos;
    }

    public void setListaMecanicos(ArrayList<Mecanico> listaMecanicos) {
        this.listaMecanicos = listaMecanicos;
    }

    public ArrayList<OrdenServicio> getListaOrdenesServicio() {
        return listaOrdenesServicio;
    }

    public void setListaOrdenesServicio(ArrayList<OrdenServicio> listaOrdenesServicio) {
        this.listaOrdenesServicio = listaOrdenesServicio;
    }

    public ArrayList<Repuesto> getListaRepuestos() {
        return listaRepuestos;
    }

    public void setListaRepuestos(ArrayList<Repuesto> listaRepuestos) {
        this.listaRepuestos = listaRepuestos;
    }

    @Override
    public String toString() {
        return "Taller{" +
                "nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                " | Clientes registrados: " + listaClientes.size() +
                " | Bicicletas en taller: " + listaBicicletas.size()+
                ", listaMecanicos=" + listaMecanicos +
                ", listaOrdenesServicio=" + listaOrdenesServicio +
                ", listaRepuestos=" + listaRepuestos +
                '}';
    }

    //Crud Cliente
    //Verificar si el cliente esta registrado, crear al cliente, agregarlo a la lista de listaClientes
    public String registrarCliente(String nombre, String identificacion, String telefono, int numeroBicicletas) {
        String resultado = "";


        Cliente clienteEncontrado = buscarCliente(identificacion);
        if (clienteEncontrado != null) {
            resultado = "No se puede agregar, ya existe";
        } else {
            Cliente cliente = new Cliente(nombre, identificacion, telefono, numeroBicicletas, this);
            listaClientes.add(cliente);
            resultado = "El cliente fue registrado correctamente";

        }


        return resultado;
    }

    public Cliente buscarCliente(String identificacion) {
        for (Cliente aux : listaClientes) {
            if (aux.getIdentificacion().equals(identificacion)) {
                return aux;
            }
        }
        return null;
    }

    //Actualizar cliente
    public String actualizarCliente(String nombre, String identificacion, String telefono, int numeroBicicletas) {
        String resultado = "";


        Cliente clienteEncontrado = buscarCliente(identificacion);
        if (clienteEncontrado == null) {
            resultado = "No existe ese cliente";
        } else {
            clienteEncontrado.setNombre(nombre);
            resultado = "El cliente fue registrado correctamente";

        }
        return resultado;
    }

    //Crud Mecanico
    //Verificar si el mecanico esta registrado, crear el mecanico, agregarlo a la lista de listaMecanicos
    public String registrarMecanico(String nombre, String telefono, String sueldo) {
        String resultado = "";


        Mecanico mecanicoEncontrado = buscarMecanico(nombre);
        if (mecanicoEncontrado != null) {
            resultado = "No se puede agregar al mecanico, ya existe";
        } else {
            Mecanico mecanico = new Mecanico(nombre, telefono, sueldo, this);
            listaMecanicos.add(mecanico);
            resultado = "El mecanico fue agregado con exito";
        }
        return resultado;
    }

    private Mecanico buscarMecanico(String nombre) {
        for (Mecanico aux : listaMecanicos) {
            if (aux.getNombre().equals(nombre)) {
                return aux;
            }
        }
        return null;
    }

    public String asignarMecanicoAOrden(String codigoOrden, String nombreMecanico) {
        OrdenServicio ordenEncontrada = buscarOrden(codigoOrden);
        Mecanico mecanicoEncontrado = buscarMecanico(nombreMecanico);
        if (ordenEncontrada == null) {
            return "Error: No existe una orden con el código " + codigoOrden;
        }
        if (mecanicoEncontrado == null) {
            return "Error: No existe un mecánico llamado " + nombreMecanico;
        }
        ordenEncontrada.getListaMecanicos().add(mecanicoEncontrado);
        mecanicoEncontrado.getListaOrdenes().add(ordenEncontrada);

        return "Éxito: El mecánico " + nombreMecanico + " ha sido asignado a la orden " + codigoOrden;
    }

    //Actualizar Mecanico
    public String actualizarMecanico(String nombre, String telefono, String sueldo) {
        String resultado = "";


        Mecanico mecanicoEncontrado = buscarMecanico(nombre);
        if (mecanicoEncontrado == null) {
            resultado = "No existe ese mecanico";
        } else {
            mecanicoEncontrado.setNombre(nombre);
            resultado = "El mecanico fue registrado correctamente";

        }
        return resultado;
    }


    //Crud Bicicleta
    //Verificar si la bicicleta ya existe, crear la bicicleta, agregarla a la lista de listaBicicletas
    public String registrarBicicleta(String marca, String serial, String color) {
        String resultado = "";


        Bicicleta bicicletaEncontrada = buscarBicicleta(serial);
        if (bicicletaEncontrada != null) {
            resultado = "No se puede agregar la bicicleta, ya existe";
        } else {
            Bicicleta bicicleta = new Bicicleta(marca, serial, color, this);
            listaBicicletas.add(bicicleta);
            resultado = "La bicicleta fue agregado con exito";
        }
        return resultado;
    }

    public Bicicleta buscarBicicleta(String serial) {
        for (Bicicleta aux : listaBicicletas) {
            if (aux.getSerial().equals(serial)) {
                return aux;
            }
        }
        return null;
    }

    //Actualizar Bicicleta
    public String actualizarBicicleta(String marca, String serial, String color) {
        String resultado = "";


        Bicicleta bicicletaEncontrada = buscarBicicleta(serial);
        if (bicicletaEncontrada == null) {
            resultado = "No existe esa bicicleta";
        } else {
            bicicletaEncontrada.setSerial(serial);
            resultado = "La bicicleta fue registrada correctamente";

        }
        return resultado;
    }


// Crud ordenServicio
    //Crud Tarea

    //Metodo para encotrar todas las bicicletas que fueron reparadas por X mecanico
    public List<Bicicleta> obtenerBicicletasPorMecanico(String nombreMecanico) {//Se crea el metodo y se agrega el parametro de nombreMecanico
        List<Bicicleta> bicicletasEncontradas = new ArrayList<>(); //Se crea una nueva lista para guardar las bicicletas encontradas


        for (OrdenServicio orden : listaOrdenesServicio) { //Se recorren las ordenes de servicio

            boolean mecanicoParticipo = false;
            for (Mecanico mecanico : orden.getListaMecanicos()) {//Si el mecanico participo entonces tomaremos las bicicletas de ese solo mecanico
                if (mecanico.getNombre().equals(nombreMecanico)) {
                    mecanicoParticipo = true;
                    break;
                }
            }


            if (mecanicoParticipo) {
                for (Bicicleta bicicleta : orden.getListaBicicletas()) {//Si se cumple la condicion de que el mecanico participo entonces se agrega la bicicleta a la lista
                    bicicletasEncontradas.add(bicicleta);
                }
            }
        }
        return bicicletasEncontradas;  //Se retorna la lista de bicicletas que fueron intervenidas por un mismo mecanico x
    }

    private OrdenServicio buscarOrden(String codigo) {
        for (OrdenServicio orden : listaOrdenesServicio) {
            if (orden.getCodigo().equals(codigo)) {
                return orden;
            }
        }
        return null;
    }
    //Crud repuesto
    private Repuesto buscarRepuesto(String nombre) {
        for (Repuesto aux : listaRepuestos) {
            if (aux.getNombre().equalsIgnoreCase(nombre)) { // Usamos ignoreCase por si escriben en mayúsculas/minúsculas
                return aux;
            }
        }
        return null;
    }
    public String registrarRepuesto(String nombre, double costo, int cantidad) {
        String resultado = "";

        Repuesto repuestoEncontrado = buscarRepuesto(nombre);
        if (repuestoEncontrado != null) {
            resultado = "No se puede agregar, el repuesto ya existe";
        } else {
            Repuesto nuevoRepuesto = new Repuesto(nombre, costo, cantidad, this);
            listaRepuestos.add(nuevoRepuesto);
            resultado = "El repuesto '" + nombre + "' fue registrado correctamente";
        }

        return resultado;
    }
    //Actualizar Repuesto
    public String actualizarRepuesto(String nombre, double nuevoCosto, int nuevaCantidad) {
        String resultado = "";

        Repuesto repuestoEncontrado = buscarRepuesto(nombre);
        if (repuestoEncontrado == null) {
            resultado = "No existe ese repuesto";
        } else {
            repuestoEncontrado.setCosto(nuevoCosto);
            repuestoEncontrado.setCantidad(nuevaCantidad);
            resultado = "El repuesto fue actualizado correctamente";
        }
        return resultado;
    }
    public String asignarRepuestoAOrden(String codigoOrden, String nombreRepuesto) {
        OrdenServicio ordenEncontrada = buscarOrden(codigoOrden);
        Repuesto repuestoEncontrado = buscarRepuesto(nombreRepuesto);
        if (ordenEncontrada == null) {
            return "Error: No existe una orden con el código " + codigoOrden;
        }
        if (repuestoEncontrado == null) {
            return "Error: El repuesto '" + nombreRepuesto + "' no está en el inventario.";
        }

        if (repuestoEncontrado.getCantidad() <= 0) {
            return "Error: No hay existencias de " + nombreRepuesto;
        }
        ordenEncontrada.getListaRepuestos().add(repuestoEncontrado);
        repuestoEncontrado.setCantidad(repuestoEncontrado.getCantidad() - 1);

        return "Éxito: Se asignó '" + nombreRepuesto + "' a la orden " + codigoOrden;
    }
    public String calcularCostoOrden(String codigoOrden) {
        OrdenServicio orden = buscarOrden(codigoOrden);

        if (orden == null) {
            return "Error: No existe una orden con el código " + codigoOrden;
        }

        // Llamamos a un método interno de la OrdenServicio (que crearemos en el paso 2)
        double costoTotal = orden.calcularCostoTotal();

        return "El costo total de la orden " + codigoOrden + " es: $" + costoTotal;
    }
    public String registrarOrdenServicio(String codigo, String descripcion, double costoBase) {
        String resultado = "";
        OrdenServicio ordenEncontrada = buscarOrden(codigo);

        if (ordenEncontrada != null) {
            resultado = "Error: Ya existe una orden con el código " + codigo;
        } else {
            OrdenServicio nuevaOrden = new OrdenServicio(codigo, descripcion, costoBase, this);
            listaOrdenesServicio.add(nuevaOrden);
            resultado = "La orden " + codigo + " ha sido registrada con éxito.";
        }

        return resultado;
    }
}







    



