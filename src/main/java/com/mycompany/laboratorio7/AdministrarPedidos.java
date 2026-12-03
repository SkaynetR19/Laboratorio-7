/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laboratorio7;
import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 *
 * @author Skaynet
 */

public class AdministrarPedidos {
    private static final String ARCHIVO_TXT = "pedidos.txt";
    private static final String ARCHIVO_DAT = "pedidos.dat";

    private final List<Pedido> pedidos;

    public AdministrarPedidos() {
        this.pedidos = new ArrayList<>();
    }

    public void agregarPedido(Pedido pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException("El pedido no puede ser nulo.");
        }
        pedidos.add(pedido);
    }

    public Pedido buscarPedidoPorId(int idBuscado) {
        for (Pedido p : pedidos) {
            if (p.getId() == idBuscado) {
                return p;
            }
        }
        return null;
    }

    public boolean eliminarPedido(int idBuscado) {
        Iterator<Pedido> it = pedidos.iterator();
        while (it.hasNext()) {
            Pedido p = it.next();
            if (p.getId() == idBuscado) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public List<Pedido> getPedidos() {return pedidos;}

    public boolean estaVacio() {return pedidos.isEmpty();}

    public void exportarPedidosTxt() {
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(ARCHIVO_TXT)))) {
            for (Pedido p : pedidos) {
                pw.println("Pedido: " + p.getId());
                pw.println("Cliente: " + p.getCliente().getNombreCompleto());
                pw.println("Canal: " + p.getMedioVenta().name());
                pw.println("Importe: " + p.calcularTotal());
                pw.println();
            }
            System.out.println("Pedidos exportados correctamente a " + ARCHIVO_TXT + ".");
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error de escritura en " + ARCHIVO_TXT + ": " + e.getMessage());
        }
    }

    public void guardarPedidosDat() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_DAT))) {
            oos.writeObject(pedidos);
            System.out.println("Pedidos guardados en " + ARCHIVO_DAT + ".");
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error al serializar pedidos en " + ARCHIVO_DAT + ": " + e.getMessage());
        }
    }
    
    public static void deserializarPedidos(List<Pedido> pedidos){
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("pedidos.dat"))){
            List<Pedido> recuperados = (List<Pedido>) ois.readObject();
            pedidos.clear();
            pedidos.addAll(recuperados);
            actualizarContador(pedidos);
            System.out.println("Pedidos leidos de pedidos.dat");
        }catch(FileNotFoundException e){
            System.out.println("Archivo no encontrado: " + e.getMessage());
        }catch(ClassNotFoundException e){
            System.out.println("Clase no encontrada: " + e.getMessage());
        }catch(IOException e){
            System.out.println("Error al Deserializar pedidos de pedidos.dat: " + e.getMessage());
        }        
    }
    
    private static void actualizarContador(List<Pedido> pedidos) {
        int maxId = 1000;
        for (Pedido p : pedidos) {
            if (p.getId() > maxId) {
                maxId = p.getId();
            }
        }
        Pedido.setContadorId(maxId);
    }
}