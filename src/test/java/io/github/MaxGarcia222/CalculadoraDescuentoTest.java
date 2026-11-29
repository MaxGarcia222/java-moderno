package io.github.MaxGarcia222;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculadoraDescuentoTest {
    private CalculadoraDescuento calculadora;


    @BeforeEach
    void setUp(){
        calculadora = new CalculadoraDescuento();
    }

    @ParameterizedTest
    @CsvSource ({"1000, 15, 850", "1500, 0, 1500", "1000, 100, 0", "999, 10, 900", "0, 0, 0"})
    void aplicarDescuentoCorrectamente (int precio, int porcentaje, int esperado){
        // Act (ejecutar)
        int resultado = calculadora.aplicar(precio, porcentaje);

        // Assert (verificar)
        assertEquals(esperado, resultado);
    }

    @ParameterizedTest
    @ValueSource (ints = {-5, 150, 250, 1000, -1000, -1, 101})
    void porcentajeInvalidoLanzaExcepcion (int porcentaje){
        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,          // qué excepción espero
                () -> calculadora.aplicar(100, porcentaje)      // el código que debería lanzarla
        );

        assertEquals("El porcentaje debe estar entre 0 y 100", error.getMessage());
    }

}