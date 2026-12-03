/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.mycompany.laboratorio7;

/**
 *
 * @author Skaynet
 */
public enum MedioVenta {
    TELEFONO("Teléfono"),
    WEB("Página web"),
    RS("Redes sociales");

    private final String descripcion;

    private MedioVenta(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion(){return descripcion;}

    @Override
    public String toString(){return descripcion;}
}