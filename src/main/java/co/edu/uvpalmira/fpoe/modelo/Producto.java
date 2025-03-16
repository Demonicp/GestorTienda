/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.modelo;

/**
 *
 * @author Juan David
 */
public class Producto {

    private int codigo;
    private String descripcion;
    private int valorSinIva;
    private Categoria categoria;
    private TipoProducto tipoProducto;

    public Producto(int codigo, String descripcion, int valorSinIva, Categoria categoria, TipoProducto tipoProducto) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.valorSinIva = valorSinIva;
        this.categoria = categoria;
        this.tipoProducto = tipoProducto;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getValorSinIva() {
        return valorSinIva;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public TipoProducto getTipoProducto() {
        return tipoProducto;
    }
    public int valorIva(){
        return (int)(this.valorSinIva +(this.valorSinIva * this.tipoProducto.getPorcentajeIva()));
        
    }
    public int valorAPagar() {
        return (int) (this.valorSinIva + (this.valorSinIva * this.tipoProducto.getPorcentajeIva()) - (this.valorSinIva * this.categoria.getPorcentajeDescuento()));
    }

}
