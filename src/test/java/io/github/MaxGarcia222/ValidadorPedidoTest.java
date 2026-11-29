package io.github.MaxGarcia222;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class ValidadorPedidoTest {
    private ValidadorPedido validador;

    @BeforeEach
    void setUp(){
        validador = new ValidadorPedido();
    }

    @Test
    void pedidoValidoNoLanzaExcepcion() {

        // Assert (verificar)
        assertDoesNotThrow(() -> validador.validar(10, 20, "max@gmail.com"));
    }

    @Test
    void cantidadCeroLanzaExcepcion() {

        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,          // qué excepción espero
                () -> validador.validar(0, 1, "kldangkd@gmail.com")   // el código que debería lanzarla
        );

        assertEquals("La cantidad debe ser mayor a 0", error.getMessage());
    }

    @Test
    void cantidadMayorAStockLanzaExcepcion() {

        IllegalStateException error = assertThrows(
                IllegalStateException.class,          // qué excepción espero
                () -> validador.validar(2, 1, "kldangkd@gmail.com")   // el código que debería lanzarla
        );

        assertEquals("Stock insuficiente", error.getMessage());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource (strings = {"kjadghkjdagmail.com", "   ", "1", "gmail.com", "ldangkdanl"})
    void emailInvalidoLanzaExcepcion (String email){
        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,          // qué excepción espero
                () -> validador.validar(2, 3, email)   // el código que debería lanzarla
        );

        assertEquals("Email inválido", error.getMessage());

    }
}
