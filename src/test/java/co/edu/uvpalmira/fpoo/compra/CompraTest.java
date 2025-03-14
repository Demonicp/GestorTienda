/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package co.edu.uvpalmira.fpoo.compra;

import co.edu.uvpalmira.fpoe.modelo.Categoria;
import co.edu.uvpalmira.fpoe.modelo.Compra;
import co.edu.uvpalmira.fpoe.modelo.Producto;
import co.edu.uvpalmira.fpoe.modelo.TipoProducto;
import java.time.LocalDate;
import java.util.List;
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
public class CompraTest {

    private Compra lacompra;

    public CompraTest() {
        try {
            this.lacompra = new Compra();
            this.lacompra.agregarCompra(new Producto(2355721, "sabroso", 3000, new Categoria(235521, "electronico", (float) 0.1), new TipoProducto("play 2 chipeada", (float) 0.1)));
            this.lacompra.agregarCompra(new Producto(2355722, "sabroso", 3000, new Categoria(235522, "electronico", (float) 0.1), new TipoProducto("ps5", (float) 0.1)));
            this.lacompra.agregarCompra(new Producto(2355723, "sabroso", 3000, new Categoria(235523, "medio Transporte-moto", (float) 0.1), new TipoProducto("tvs raider 125", (float) 0.1)));
            this.lacompra.agregarCompra(new Producto(2355724, "sabroso", 3000, new Categoria(235524, "electronico-videoJuegos", (float) 0.1), new TipoProducto("mando ps5", (float) 0.1)));
            this.lacompra.agregarCompra(new Producto(2355725, "sabroso", 3000, new Categoria(235525, "electronico-computo", (float) 0.1), new TipoProducto("rx 6600xt", (float) 0.1)));

        } catch (Exception exc) {

        }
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
     * Test of totalApagar method, of class Compra.
     */
    @Test
    public void testValorTotal() {
        System.out.println("valorTotal");

        int expResult = 15000;
        int result = this.lacompra.totalApagar();
        assertEquals(expResult, result);

    }

    /**
     * Test of conceptoDescuento method, of class Compra.
     */
    @Test
    public void testConceptoDescuento() {
        System.out.println("conceptoDescuento");
        int expResult = 1500;
        int result = this.lacompra.conceptoDescuento();
        assertEquals(expResult, result);

    }

}
