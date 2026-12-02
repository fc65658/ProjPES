package pt.fc.ul.projpes;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Testes da classe App.
 */
public class AppTest {

    /**
     * Verifica se a soma de dois números está correta.
     */
    @Test
    public void sumReturnsCorrectResult() {
        assertEquals(5, App.sum(2, 3));
    }
}
