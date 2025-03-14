/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.modelo;

/**
 *
 * @author Juan David
 */
public class Categoria {

    private int codigo;
    private String nombre;
    private float porcentajeDescuento;

    public Categoria(int codigo, String nombre, float porcentajeDescuento) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public float getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

}
