package co.edu.uvpalmira.fpoe.app;


import co.edu.uvpalmira.fpoe.iu.NewJDialog;
import co.edu.uvpalmira.fpoe.logica.LogicaNegocio;
import co.edu.uvpalmira.fpoe.modelo.Asesor;
import co.edu.uvpalmira.fpoe.modelo.Asesor;
import co.edu.uvpalmira.fpoe.modelo.Categoria;
import co.edu.uvpalmira.fpoe.modelo.Categoria;
import co.edu.uvpalmira.fpoe.modelo.Cliente;
import co.edu.uvpalmira.fpoe.modelo.Cliente;
import co.edu.uvpalmira.fpoe.modelo.Producto;
import co.edu.uvpalmira.fpoe.modelo.Producto;
import co.edu.uvpalmira.fpoe.modelo.TipoProducto;
import co.edu.uvpalmira.fpoe.modelo.TipoProducto;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author Juan David
 */
public class app {
    // Creación de clientes
     public static void main(String[] args) throws Exception {
        // TODO code application logic here
   
    Cliente cliente1 = new Cliente("cliente1@email.com", 1001, "Juan", "Pérez", "123456789");
    Cliente cliente2 = new Cliente("cliente2@email.com", 1002, "Ana", "Gómez", "987654321");
    Cliente cliente3 = new Cliente("cliente3@email.com", 1003, "Carlos", "Rodríguez", "456123789");

    // Creación de asesores
    Asesor asesor1 = new Asesor(2001, "Sofía", "Martínez", "321654987");
    Asesor asesor2 = new Asesor(2002, "Miguel", "Fernández", "654987321");

    // Creación de un tipo de producto
    TipoProducto tipoTecnologia = new TipoProducto("Tecnología", 0.15f);

    // Creación de categorías
    Categoria categoriaComputadores = new Categoria(1, "Computadores", 0.10f);
    Categoria categoriaTelevisores = new Categoria(2, "Televisores", 0.08f);
    Categoria categoriaSonido = new Categoria(3, "Sonido", 0.05f);

    // Creación de productos
    Producto producto1 = new Producto(101, "Laptop Gamer", 3000000, categoriaComputadores, tipoTecnologia);
    Producto producto2 = new Producto(102, "PC de escritorio", 2500000, categoriaComputadores, tipoTecnologia);
    Producto producto3 = new Producto(103, "Smart TV 55\"", 1800000, categoriaTelevisores, tipoTecnologia);
    Producto producto4 = new Producto(104, "Smart TV 65\"", 2500000, categoriaTelevisores, tipoTecnologia);
    Producto producto5 = new Producto(105, "Barra de Sonido", 800000, categoriaSonido, tipoTecnologia);
    Producto producto6 = new Producto(106, "Sistema de sonido 5.1", 1500000, categoriaSonido, tipoTecnologia);

    /**
     * @param args the command line arguments
     */
            //Creación de la lógica
        LogicaNegocio logicaNegocio = new LogicaNegocio();
        
        //Agregar los objetos creados a la lógica
        logicaNegocio.agregar(cliente1);
        logicaNegocio.agregar(cliente2);
        logicaNegocio.agregar(cliente3);
        logicaNegocio.agregar(asesor1);
        logicaNegocio.agregar(asesor2);
        logicaNegocio.agregar(tipoTecnologia);
        logicaNegocio.agregar( categoriaComputadores );
        logicaNegocio.agregar(categoriaTelevisores );
        logicaNegocio.agregar(categoriaSonido);
        logicaNegocio.agregar(producto1);
        logicaNegocio.agregar(producto2);
        logicaNegocio.agregar(producto3);
        logicaNegocio.agregar(producto4);
        logicaNegocio.agregar(producto5);
        
        
        new NewJDialog(logicaNegocio).setVisible(true);
    
    
    }

}
