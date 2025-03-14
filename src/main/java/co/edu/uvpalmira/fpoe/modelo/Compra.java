/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package co.edu.uvpalmira.fpoe.modelo;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author Juan David
 */
public class Compra {

    List<Producto> losProductos = new LinkedList<>();
    private Asesor elAsesor;
    private Cliente elCliente;
    private LocalDate date;

    public List<Producto> getLosProductos() {
        return losProductos;
    }

    public Asesor getElAsesor() {
        return elAsesor;
    }

    public Cliente getElCliente() {
        return elCliente;
    }

    public LocalDate getDate() {
        return date;
    }

    public void agregarCompra(Producto unProducto) throws Exception {

        for (Producto p : this.losProductos) {
            if (p.getCategoria().getCodigo() == unProducto.getCategoria().getCodigo()) {
                throw new Exception("el producto ya esta en la lista");
            }

        }
        this.losProductos.add(unProducto);
    }

    public int totalApagar() {
        int total = 0;
        for (Producto p : this.losProductos) {
            total += p.valorAPagar();
        }
        return total;
    }

    public int conceptoDescuento() {
        int descuentoTotal = 0;
        for (Producto p : this.losProductos) {
            descuentoTotal += (int) (p.getValorSinIva() * p.getCategoria().getPorcentajeDescuento());
        }
        return descuentoTotal;
    }

}
