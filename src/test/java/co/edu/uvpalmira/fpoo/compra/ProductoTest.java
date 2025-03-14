/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package co.edu.uvpalmira.fpoo.compra;

import co.edu.uvpalmira.fpoe.modelo.Categoria;
import co.edu.uvpalmira.fpoe.modelo.Producto;
import co.edu.uvpalmira.fpoe.modelo.TipoProducto;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Juan David
 */
public class ProductoTest {
    
    public ProductoTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

 

    /**
     * Test of valorAPagar method, of class Producto.
     */
    @Test
    public void testValorAPagar() {
        System.out.println("valorAPagar");
        Producto instance = new Producto(1234,"muy bueno",4000,new Categoria(234,"especial", (float) 0.1),new TipoProducto("especiali", (float) 0.05));
        int expResult = 3800;
        int result = instance.valorAPagar();
        assertEquals(expResult, result);
        
    }
    
}
