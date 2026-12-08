package calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TesteCalculadora {

    private final Calculadora calculadora = new Calculadora();

    private void executar(String nome, int a, int b, String op, String esperado) {
        String obtido = calculadora.calc(a, b, op);
        System.out.println("[" + nome + "] entrada: " + a + " " + op + " " + b
                + " | esperado: " + esperado + " | obtido: " + obtido);
        assertEquals(esperado, obtido);
    }

    @Test
    void testeSoma() {
        executar("Soma", 5, 3, "+", "8");
    }

    @Test
    void testeSubtracao() {
        executar("Subtração", 10, 4, "-", "6");
    }

    @Test
    void testeMultiplicacao() {
        executar("Multiplicação", 6, 7, "*", "42");
    }

    @Test
    void testeDivisao() {
        executar("Divisão", 10, 4, "/", "2.5");
    }

    @Test
    void testeDivisaoPorZero() {
        executar("Divisão por zero", 10, 0, "/", "Erro: divisão por zero");
    }

    @Test
    void testeOperacaoInvalida() {
        executar("Operação inválida", 10, 5, "%", "Erro: operação inválida");
    }
}
