/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.laboratorio7;


import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author rojas
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdministrarPedidos adminPedidos = new AdministrarPedidos();
        int opcion = -1;

        System.out.println("=== Sistema de Ventas - Mat-Noodles SRL ===");

        while (opcion != 8) {
            mostrarMenu();
            try {
                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {
                    case 1 -> agregarPedido(adminPedidos, sc);
                    case 2 -> buscarPedido(adminPedidos, sc);
                    case 3 -> eliminarPedido(adminPedidos, sc);
                    case 4 -> listarPedidos(adminPedidos);
                    case 5 -> adminPedidos.exportarPedidosTxt();
                    case 6 -> adminPedidos.guardarPedidosDat();
                    case 7 -> AdministrarPedidos.deserializarPedidos(adminPedidos.getPedidos());
                    case 8 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción invalida. Elija entre 1 y 8.");
                }
            } catch (InputMismatchException e) {
                System.out.println("¡Error de entrada! Debe ingresar un número del 1 al 8.");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        }

        sc.close();
    }

    public static void mostrarMenu() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Agregar pedido");
        System.out.println("2. Buscar pedido");
        System.out.println("3. Eliminar pedido");
        System.out.println("4. Lista pedidos");
        System.out.println("5. Exportar pedidos a TXT");
        System.out.println("6. Guardar pedidos (Serializacion)");
        System.out.println("7. Recuperar pedidos (Deserializacion)");
        System.out.println("8. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    public static void agregarPedido(AdministrarPedidos adminPedidos, Scanner sc) {
        Cliente cliente = cargarCliente(sc);
        MedioVenta medioVenta = cargarMedioVenta(sc);
        Pedido pedido = new Pedido(cliente, medioVenta);
        cargarPedido(pedido, sc);
        adminPedidos.agregarPedido(pedido);
        System.out.println("\nPedido agregado con exito.");
        mostrarResumen(pedido);
    }

    public static void buscarPedido(AdministrarPedidos adminPedidos, Scanner sc) {
        if (adminPedidos.estaVacio()) {
            System.out.println("No hay pedidos registrados todavia.");
            return;
        }

        try {
            System.out.print("Ingrese nro de pedido a buscar: ");
            int idBuscado = sc.nextInt();
            sc.nextLine();

            Pedido encontrado = adminPedidos.buscarPedidoPorId(idBuscado);
            if (encontrado != null) {
                mostrarResumen(encontrado);
            } else {
                System.out.println("No se encontraron pedidos para el id#" + idBuscado);
            }
        } catch (InputMismatchException e) {
            System.out.println("Valor ingresado invalido: debe ingresar un número entero.");
            sc.nextLine();
        }
    }

    public static void eliminarPedido(AdministrarPedidos adminPedidos, Scanner sc) {
        if (adminPedidos.estaVacio()) {
            System.out.println("No hay pedidos registrados todavia.");
            return;
        }

        try {
            System.out.print("Ingrese el Id a eliminar: ");
            int idBuscar = sc.nextInt();
            sc.nextLine();

            if (adminPedidos.eliminarPedido(idBuscar)) {
                System.out.println("Pedido #" + idBuscar + " eliminado!");
            } else {
                System.out.println("No se encontro pedidos con el id #" + idBuscar);
            }
        } catch (InputMismatchException e) {
            System.out.println("Valor ingresado invalido: debe ingresar un número entero.");
            sc.nextLine();
        }
    }

    public static void listarPedidos(AdministrarPedidos adminPedidos) {
        if (adminPedidos.estaVacio()) {
            System.out.println("No hay pedidos registrados todavia.");
            return;
        }

        List<Pedido> pedidos = adminPedidos.getPedidos();
        System.out.println("\n=== LISTADO DE PEDIDOS (" + pedidos.size() + ") ===");
        for (int i = 0; i < pedidos.size(); i++) {
            System.out.println("\nPedido #" + (i + 1));
            mostrarResumen(pedidos.get(i));
        }
    }

    public static Cliente cargarCliente(Scanner sc) {
        while (true) {
            try {
                System.out.print("Nombre del cliente: ");
                String nombre = sc.nextLine();
                System.out.print("Apellido del cliente: ");
                String apellido = sc.nextLine();
                System.out.print("Email: ");
                String mail = sc.nextLine();
                System.out.print("Telefono: ");
                String telefono = sc.nextLine();
                System.out.print("Direccion: ");
                String direccion = sc.nextLine();

                return new Cliente(nombre, apellido, mail, telefono, direccion);
            } catch (IllegalArgumentException e) {
                System.out.println("Error de validación: " + e.getMessage() + " Intente de nuevo.\n");
            }
        }
    }

    public static MedioVenta cargarMedioVenta(Scanner sc) {
        while (true) {
            try {
                MedioVenta[] medios = MedioVenta.values();
                System.out.println("\n--- Medio de Venta ---");
                for (int i = 0; i < medios.length; i++) {
                    System.out.println((i + 1) + ". " + medios[i].getDescripcion());
                }
                System.out.print("Elija una opción (1-" + medios.length + "): ");
                int op = sc.nextInt();
                sc.nextLine();

                if (op < 1 || op > medios.length) {
                    throw new IllegalArgumentException("Opción de medio de venta fuera de rango.");
                }
                return medios[op - 1];
            } catch (InputMismatchException e) {
                System.out.println("¡Error de entrada (InputMismatchException)! Ingrese un número.");
                sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("¡Error de argumento (IllegalArgumentException)! " + e.getMessage());
            }
        }
    }

    public static void cargarPedido(Pedido pedido, Scanner sc) {
        boolean continuarCargando = false;

        do {
            try {
                TipoPasta[] tipos = TipoPasta.values();
                System.out.println("\n--- Agregar Pasta al Pedido ---");
                for (int i = 0; i < tipos.length; i++) {
                    String unidad = tipos[i].esPorCaja() ? "caja" : "kg";
                    System.out.println((i + 1) + "- " + tipos[i].getNombre() + " ($" + tipos[i].getPrecioUnitario() + " / " + unidad + ")");
                }
                System.out.print("Elija tipo de pasta (1-" + tipos.length + "): ");
                int idx = sc.nextInt();
                if (idx < 1 || idx > tipos.length) {
                    sc.nextLine();
                    throw new IllegalArgumentException("Tipo de pasta invalido.");
                }
                TipoPasta elegido = tipos[idx - 1];

                System.out.print("Ingrese cantidad (" + (elegido.esPorCaja() ? "cajas" : "kg") + "): ");
                double cantidadIngresada = sc.nextDouble();
                sc.nextLine();

                ItemPedido item = new ItemPedido(elegido, cantidadIngresada);
                pedido.agregarItem(item);

                System.out.print("Desea agregar otro tipo de pasta? (s/n): ");
                String rta = sc.nextLine().trim();
                if (rta.equalsIgnoreCase("n")) {
                    if (pedido.getItems().isEmpty()) {
                        throw new ArithmeticException("Debe cargar al menos un ítem antes de finalizar.");
                    }
                    continuarCargando = false;
                } else {
                    continuarCargando = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("¡Error de entrada (InputMismatchException)! Ingresó un formato numérico inválido.");
                sc.nextLine();
            } catch (PedidoInvalidoException e) {
                System.out.println("¡Error de negocio (PedidoInvalidoException)! " + e.getMessage());
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("Error (" + e.getClass().getSimpleName() + "): " + e.getMessage());
            }
        } while (continuarCargando);
    }

    public static void mostrarResumen(Pedido pedido) {
        System.out.println("\n========================================");
        System.out.println("          RESUMEN DEL PEDIDO            ");
        System.out.println("========================================");
        System.out.println("ID: " + pedido.getId());
        System.out.println("Cliente: " + pedido.getCliente().getNombreCompleto());
        System.out.println("Contacto: " + pedido.getCliente().getTelefono() + " | " + pedido.getCliente().getMail());
        System.out.println("Direccion de entrega: " + pedido.getCliente().getDireccion());
        System.out.println("Medio de Origen: " + pedido.getMedioVenta().getDescripcion());
        System.out.println("Detalle de productos:");

        for (ItemPedido item : pedido.getItems()) {
            System.out.println(item);
        }

        System.out.println("----------------------------------------");
        System.out.println("TOTAL A PAGAR: $" + pedido.calcularTotal());
        System.out.println("========================================");
    }
}