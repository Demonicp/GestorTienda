/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.modelo;

/**
 *
 * @author Juan David
 */
public class TipoProducto {

    private String nombre;
    private float porcentajeIva;

    public TipoProducto(String nombre, float porcentajeIva) {
        this.nombre = nombre;
        this.porcentajeIva = porcentajeIva;
    }

    public String getNombre() {
        return nombre;
    }

    public float getPorcentajeIva() {
        return porcentajeIva;
    }

}
