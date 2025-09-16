package org.example;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MathFunctionsTest {

    @Property(tries = 100)
    void maiorQueONumeroOriginal(@ForAll @IntRange(min = 1, max = Integer.MAX_VALUE / 2) int number){
        int numeroOriginal = number;
        int numeroDuplicado = MathFunctions.multiplyByTwo(numeroOriginal);
        assertTrue(numeroDuplicado > numeroOriginal,
                () -> "O numero duplicado " + numeroDuplicado + " nao e maior que o " + numeroOriginal);
//    Teste falhou pois 0 * 2 nao e maior que 0
//        Para resolver isso devemos colocar minimo int = 1
//        Teste falhou novamente pois se o numero passar
//        o valor maximo do int, resulta em negativo devido ao overflow
//        para isso colocaremos que o max e Integer.MAX_VALUE / 2
    }

    @Property(tries = 100)
    void dobroSeraPar(@ForAll @IntRange(min = 1, max = Integer.MAX_VALUE /2)int number){
        int numeroOriginal = number;
        int numeroDuplicado = MathFunctions.multiplyByTwo(numeroOriginal);
        if (numeroOriginal % 2 == 0){
            assertTrue(numeroDuplicado % 2 == 0,
                    "O dobro de " + numeroOriginal + " deveria ser par, mas foi " + numeroDuplicado);
        }
    }

}