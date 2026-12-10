package io.github.MaxGarcia222;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    private List<Producto> lista;

    @BeforeEach
    void setUp() {
        Producto p1 = new Producto("Harina", 1200, 0);
        Producto p2 = new Producto("Aceite", 2200, 1);
        Producto p3 = new Producto("Vinagre", 1500, 4);
        Producto p4 = new Producto("Fideo", 2400, 2);
        Producto p5 = new Producto("Polenta", 1000, 5);
        Producto p6 = new Producto("ProductoPrueba", 100000, 0);

        lista = new ArrayList<>(List.of(p1, p2, p3, p4, p5, p6));
    }

    @Test
    void ordenarPorPrecio (){
        lista.sort(Comparator.comparing(Producto::getPrecio));
        assertEquals(1000, lista.get(0).getPrecio());
    }

    @Test
    void ordenarPorPrecioDeMayorAMenor(){
        lista.sort(Comparator.comparing(Producto::getPrecio).reversed());
        assertEquals(100000, lista.get(0).getPrecio());
    }

    @Test
    void ordenarPorNombre (){
        lista.sort(Comparator.comparing(Producto::getNombre));
        assertEquals("Aceite", lista.get(0).getNombre());
    }

    @Test
    void ordenarPorPrecioYDespuesPorNombre (){
        lista.add(0, new Producto("Sal", 1000, 3));
        lista.sort(Comparator.comparing(Producto::getPrecio).thenComparing(Producto::getNombre));
        assertEquals(1000, lista.get(0).getPrecio());
        assertEquals("Polenta", lista.get(0).getNombre());
        assertEquals(1000, lista.get(1).getPrecio());
        assertEquals("Sal", lista.get(1).getNombre());


    }



    @Test
    void sinStock (){
        Predicate<Producto> sinStock = producto -> producto.getStock() == 0;
        assertTrue(sinStock.test(lista.get(0)));
        assertFalse(sinStock.test(lista.get(1)));
    }

    @Test
    void etiqueta (){
        Function<Producto, String> etiqueta =(producto -> producto.getNombre() + " - " + producto.getPrecio());
        assertEquals("Harina - 1200", etiqueta.apply(lista.get(0)));
    }

    @Test
    void disponibleYBarato (){
        Predicate<Producto> sinStock = producto -> producto.getStock() == 0;
        Predicate<Producto> esBarato = producto -> producto.getPrecio() < 2000;

        Predicate<Producto> disponibleYBarato = sinStock.negate().and(esBarato);

        assertTrue(disponibleYBarato.test(lista.get(2)));
        assertFalse(disponibleYBarato.test(lista.get(1)));
        assertFalse(disponibleYBarato.test(lista.get(0)));
        assertFalse(disponibleYBarato.test(lista.get(5)));
    }
}
