/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.mycompany.laboratorio7;

/**
 *
 * @author Skaynet
 */
public enum TipoPasta {
    FIDEOS_AL_HUEVO("Fideos al huevo", 4200.0, false),
    NOQUIS("Ñoquis", 4500.0, false),
    RAVIOLES("Ravioles", 5300.0, true),
    AGNOLOTIS("Agnolotis", 5800.0, true);

    private final String nombre;
    private final double precioUnitario;
    private final boolean porCaja;

    private TipoPasta(String nombre, double precioUnitario, boolean porCaja) {
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.porCaja = porCaja;
    }

    public String getNombre(){return nombre;}
    public double getPrecioUnitario(){return precioUnitario;}
    public boolean esPorCaja(){return porCaja;}

    @Override
    public String toString(){return nombre;}
}