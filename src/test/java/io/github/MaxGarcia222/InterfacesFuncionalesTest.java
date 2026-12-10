package io.github.MaxGarcia222;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.*;


public class InterfacesFuncionalesTest {
    @Test
    void validarEmail () {
        Predicate<String> emailValido = email -> email != null && email.contains("@");
        assertTrue(emailValido.test("max@gmail.com"));
        assertFalse(emailValido.test(null));
        assertFalse(emailValido.test("maxgmail.com"));
    }

    @Test
    void calcularPrecioConIva (){
        Function<Double, Double> conIva = precio -> precio *121/100;
        assertEquals(1210, conIva.apply(1000.0));
    }

    @Test
    void devolverDiaActual (){
        Supplier<LocalDate> hoy = () -> LocalDate.now();
        assertEquals(LocalDate.now(), hoy.get());
    }

    @Test
    void mostrarMensajes(){
        List<String> mensajes = new ArrayList<>();
        Consumer<String> agregar = texto -> mensajes.add(texto);
        agregar.accept("hola");
        assertEquals(List.of("hola"), mensajes);
    }




}
