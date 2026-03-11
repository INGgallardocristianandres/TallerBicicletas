package co.edu.uniquindio.poo.app;

import co.edu.uniquindio.poo.model.Bicicleta;
import co.edu.uniquindio.poo.model.Cliente;
import co.edu.uniquindio.poo.model.Taller;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Configuración inicial del taller
        String nombreTaller = JOptionPane.showInputDialog("Nombre del taller:");
        String direccionTaller = JOptionPane.showInputDialog("Dirección del taller:");
        Taller taller = new Taller(nombreTaller, direccionTaller);

        int opcion = -1;

        while (opcion != 0) {
            String menu = "--- MENÚ TALLER DE BICICLETAS ---\n" +
                    "1. Agregar Cliente\n" +
                    "2. Buscar Cliente\n" +
                    "3. Modificar Cliente\n" +
                    "4. Agregar Bicicleta\n" +
                    "5. Buscar Bicicleta\n"+
                    "6. Agregar Mecánico\n" +
                    "7. Asignar Mecánico a Orden\n" +
                    "8. Asignar Repuesto a Orden\n" +
                    "9. Calcular Costo de una Orden\n" +
                    "10. Asignar Nueva Orden de Servicio\n" +
                    "0. Salir\n\n" +
                    "Seleccione una opción:";

            try {
                String input = JOptionPane.showInputDialog(null, menu);
                if (input == null) break;
                opcion = Integer.parseInt(input);

                switch (opcion) {
                    case 1: // Agregar Cliente
                        String nombreCliente = JOptionPane.showInputDialog("Nombre del cliente:");
                        String idCliente = JOptionPane.showInputDialog("Ingrese el id del cliente:");
                        String telefonoCliente = JOptionPane.showInputDialog("Ingrese el numero telefonico del Cliente:");
                        int bicicletasCliente = Integer.valueOf(JOptionPane.showInputDialog("Ingrese la cantidad de bicicletas que posee el cliente"));
                        mostrarMensaje(taller.registrarCliente(nombreCliente,idCliente,telefonoCliente, bicicletasCliente));
                        break;

                    case 2: //Buscar al cliente
                        String buscarId = JOptionPane.showInputDialog("Ingrese el id del cliente que quiere buscar:");
                        Cliente clienteEncontrado = taller.buscarCliente(buscarId);
                        if (clienteEncontrado != null) {
                            mostrarMensaje("Cliente encontrado:\n" + clienteEncontrado.toString());
                        } else {
                            mostrarMensaje("Error: No existe un cliente con el ID " + buscarId);
                        }
                        break;

                    case 3: //Modificar al cliente
                        String modificarIdCliente = JOptionPane.showInputDialog("Ingrese el id del cliente a modificar:");
                        String nuevoNombre = JOptionPane.showInputDialog("Nuevo nombre:");
                        String nuevoTelefono = JOptionPane.showInputDialog("Nuevo teléfono:");
                        int nuevoNumB = Integer.parseInt(JOptionPane.showInputDialog("Nueva cantidad bicis:"));
                        mostrarMensaje(taller.actualizarCliente(nuevoNombre, modificarIdCliente, nuevoTelefono, nuevoNumB));
                        break;

                    case 4: //Agregar Bicicletas
                        String marcaBicicleta = JOptionPane.showInputDialog("Ingrese la marca de la bicicleta");
                        String serialBicicleta = JOptionPane.showInputDialog("Ingrese el serial de la bicicleta");
                        String colorBicicleta = JOptionPane.showInputDialog("Ingrese el color de la bicicleta");
                        mostrarMensaje(taller.registrarBicicleta(marcaBicicleta,serialBicicleta,colorBicicleta));
                        break;
                    case 5: // Buscar una bicicleta
                        String serialBusqueda = JOptionPane.showInputDialog("Ingrese el serial de la bicicleta que quiere buscar:");
                        Bicicleta bicicletaEncontrada = taller.buscarBicicleta(serialBusqueda);
                        if (bicicletaEncontrada != null) {
                            mostrarMensaje("Bicicleta localizada:\n" + bicicletaEncontrada.toString());
                        } else {
                            mostrarMensaje("Error: La bicicleta con serial " + serialBusqueda + " no está registrada.");
                        }
                        break;
                    case 6://Agregar mecanico
                        String nombreMecanico = JOptionPane.showInputDialog("Ingrese el nombre del mecanico");
                        String telefonoMecanico = JOptionPane.showInputDialog("Ingrese el telefono del mecanico");
                        String  sueldoMecanico =  JOptionPane.showInputDialog("Ingrese el sueldo del mecanico");
                        mostrarMensaje(taller.registrarMecanico(nombreMecanico,telefonoMecanico,sueldoMecanico));
                        break;
                    case 7: //Asignar Mecanico a orden
                        String codigoOrden = JOptionPane.showInputDialog("Ingrese el codigo de la orden a la cual sera asignado el mecanico");
                        String nombreMecanicoOrden = JOptionPane.showInputDialog("Ingrese el nombre del mecanico al cual se le asignara la orden ");
                        String asignado = taller.asignarMecanicoAOrden(codigoOrden,nombreMecanicoOrden);
                        mostrarMensaje(asignado);
                        break;
                    case 8 : //Asignar repuesto a orden
                        String codigoOrdenRepuesto = JOptionPane.showInputDialog("Ingrese el codigo de la orden que va a asignar");
                        String nombreRepuesto = JOptionPane.showInputDialog("Ingrese el nombre del repuesto que se agregara a la orden");
                        String repuestoAsignado = taller.asignarRepuestoAOrden(codigoOrdenRepuesto,nombreRepuesto);
                        mostrarMensaje(repuestoAsignado);
                        break;
                    case 9: //Calcular costo total de la orden
                        String codigoOrdenaCalcular = JOptionPane.showInputDialog("Ingrese el codigo de la orden a la cual se la calculara el costo total");
                        String costoOrden = taller.calcularCostoOrden(codigoOrdenaCalcular);
                        mostrarMensaje(costoOrden);
                        break;
                    case 10: //Asignar nueva orden de servicio
                        String codigoNuevaOrden = JOptionPane.showInputDialog("Ingrese el código único de la orden:");
                        String descripcionOrden = JOptionPane.showInputDialog("Descripción del servicio:");
                        double costoBase = Double.valueOf(JOptionPane.showInputDialog("Ingrese el costo base del servicio:"));
                        String resultadoRegistro = taller.registrarOrdenServicio(codigoNuevaOrden, descripcionOrden, costoBase);
                        mostrarMensaje(resultadoRegistro);
                        break;
                    case 0:
                        mostrarMensaje("Saliendo del sistema...");
                        break;

                    default:
                        mostrarMensaje("Opción no válida.");
                }
            } catch (NumberFormatException e) {
                mostrarMensaje("Error: Ingrese un número válido.");
            }
        }
    }

    public static void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje);
    }
}
