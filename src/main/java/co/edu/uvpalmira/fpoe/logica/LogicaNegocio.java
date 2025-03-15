/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.logica;

import co.edu.uvpalmira.fpoe.modelo.Asesor;
import co.edu.uvpalmira.fpoe.modelo.Categoria;
import co.edu.uvpalmira.fpoe.modelo.Cliente;
import co.edu.uvpalmira.fpoe.modelo.Compra;
import co.edu.uvpalmira.fpoe.modelo.Producto;

import co.edu.uvpalmira.fpoe.modelo.TipoProducto;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author Juan David
 */
public class LogicaNegocio {
   
    
    private List<Cliente>clientes=new LinkedList<>();
    private List<Asesor>asesores=new LinkedList<>();
    private List<Compra>compras=new LinkedList<>();
    private List<TipoProducto>tipoProductos=new LinkedList<>();
    private List<Producto> productos=new LinkedList<>();
    private List<Categoria>categorias=new LinkedList<>();
    
     //en bases de datos va ser=insert tabla values()
    //podemos dejar dos funciones con el mismo nombre solo si reciben diferentes parametros 
    
    public void agregar(TipoProducto tp){
        this.tipoProductos.add(tp);}
    
    public void agregar(Asesor a){
        this.asesores.add(a);
        }
    
    public void agregar(Categoria ct)throws Exception{
        for(Categoria categoria_i:categorias){
            if(categoria_i.getCodigo()==ct.getCodigo())
                throw new Exception("no se debe registrar dos categorIAS CON EL MISMO PRODUCTO");
        }
        
        this.categorias.add(ct);
    }
        
    public void agregar(Producto pt) throws Exception{
        for (Producto producto_i:productos){
            if(producto_i.getCodigo()==pt.getCodigo())
                throw new Exception("no registrar dos productos con el mismo codigo");
        }
        this.productos.add(pt);
        
    }
    
    public void agregar(Cliente cl)throws Exception{
        //para que funcione es necesario implementar el metodo overriding 
        if (this.clientes.contains(cl))
            throw new Exception("no se debe registrar dos clientes com la misma cedula ");
        this.clientes.add(cl);
        
    }
    
    public Producto buscarProducto(int codigo)throws Exception{
        for(Producto producto_i:productos){
            if(codigo==producto_i.getCodigo())
                return producto_i;
            
        }
        throw new Exception("no se encontro el producto");
    }
        
    
 
    
    
            
    
}

    

