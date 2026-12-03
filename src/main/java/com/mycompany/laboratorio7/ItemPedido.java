/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laboratorio7;
import java.io.Serializable;
/**
 *
 * @author rojas
 */
public class ItemPedido implements Serializable{
    private final TipoPasta tipoPasta;
    private final double cantidad;

    public ItemPedido(TipoPasta tipoPasta, double cantidad) throws PedidoInvalidoException {
        if (tipoPasta == null) {
            throw new IllegalArgumentException("El tipo de pasta no puede ser nulo.");
        }
        validarCantidad(tipoPasta, cantidad);
        this.tipoPasta = tipoPasta;
        this.cantidad = cantidad;
    }

    private void validarCantidad(TipoPasta tipo, double cantidad) throws PedidoInvalidoException {
        if (tipo.esPorCaja()) {
            if (cantidad % 1 != 0) {
                throw new PedidoInvalidoException("La cantidad de cajas no puede ser un número con coma.");
            }
            if (cantidad <= 0) {
                throw new PedidoInvalidoException("La cantidad de cajas debe ser mayor a 0.");
            }
        } else {
            if (cantidad <= 0) {
                throw new PedidoInvalidoException("Los kg deben ser mayor a 0.");
            }
            if (cantidad > 10) {
                throw new PedidoInvalidoException("Los kg no pueden superar los 10kg.");
            }
        }
    }

    public TipoPasta getTipoPasta(){return tipoPasta;}
    public double getCantidad(){return cantidad;}

    public double calcularSubtotal(){
        return this.cantidad * this.tipoPasta.getPrecioUnitario();
    }

    @Override
    public String toString() {
        String unidad = tipoPasta.esPorCaja() ? " cajas" : " kg";
        return "Pedido:\n Pasta: " + tipoPasta.getNombre() + ": " + cantidad + unidad
                + " |Precio Unitario: $" + tipoPasta.getPrecioUnitario() + " -> Subtotal: $" + calcularSubtotal();
    }
}