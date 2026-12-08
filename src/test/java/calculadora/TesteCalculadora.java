package calculadora;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Testes unitários da classe {@link Calculadora}.
 * <p>
 * Cada teste imprime a entrada utilizada, o resultado esperado e o obtido.
 *
 * @author Matheus R. Teixeira
 * @version 2.0
 */
public class TesteCalculadora {

    private final Calculadora calculadora = new Calculadora();

    /**
     * Executa um cenário de teste, imprime os dados e valida o resultado.
     *
     * @param nome     nome do cenário
     * @param a        primeiro operando
     * @param b        segundo operando
     * @param op       operador
     * @param esperado resultado esperado
     */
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
