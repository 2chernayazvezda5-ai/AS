package calculadora;

/**
 * Módulo de cálculos matemáticos básicos do aplicativo FinançApp.
 * <p>
 * Realiza soma, subtração, multiplicação e divisão. A classe nunca lança
 * exceções: erros como divisão por zero e operações inválidas são
 * retornados como mensagens de texto, evitando interromper a execução.
 *
 * @author Matheus R. Teixeira
 * @version 2.0
 */
public class Calculadora {

    /** Mensagem retornada quando o operador informado não é suportado. */
    private static final String MSG_OPERACAO_INVALIDA = "Erro: operação inválida";

    /** Mensagem retornada quando se tenta dividir por zero. */
    private static final String MSG_DIVISAO_POR_ZERO = "Erro: divisão por zero";

    /**
     * Executa uma operação matemática entre dois números inteiros.
     *
     * @param a        primeiro operando
     * @param b        segundo operando
     * @param operador operação desejada: "+", "-", "*" ou "/"
     * @return o resultado da operação como texto, ou uma mensagem de erro
     *         caso o operador seja inválido (ou nulo) ou ocorra divisão por zero
     */
    public String calc(int a, int b, String operador) {
        // Operador nulo seria causa de NullPointerException no switch
        if (operador == null) {
            return MSG_OPERACAO_INVALIDA;
        }

        return switch (operador) {
            case "+" -> String.valueOf(somar(a, b));
            case "-" -> String.valueOf(subtrair(a, b));
            case "*" -> String.valueOf(multiplicar(a, b));
            case "/" -> dividir(a, b);
            default -> MSG_OPERACAO_INVALIDA;
        };
    }

    /**
     * Soma dois números.
     *
     * @param a primeiro operando
     * @param b segundo operando
     * @return a soma de a e b
     */
    private int somar(int a, int b) {
        return a + b;
    }

    /**
     * Subtrai o segundo número do primeiro.
     *
     * @param a minuendo
     * @param b subtraendo
     * @return a diferença entre a e b
     */
    private int subtrair(int a, int b) {
        return a - b;
    }

    /**
     * Multiplica dois números.
     *
     * @param a primeiro fator
     * @param b segundo fator
     * @return o produto de a por b
     */
    private int multiplicar(int a, int b) {
        return a * b;
    }

    /**
     * Divide o primeiro número pelo segundo, com resultado decimal.
     *
     * @param dividendo número a ser dividido
     * @param divisor   número pelo qual se divide
     * @return o quociente como texto, ou mensagem de erro se o divisor for zero
     */
    private String dividir(int dividendo, int divisor) {
        // Impede a divisão por zero
        if (divisor == 0) {
            return MSG_DIVISAO_POR_ZERO;
        }
        // Cast para double preserva a parte decimal (ex.: 10 / 4 = 2.5)
        return String.valueOf((double) dividendo / divisor);
    }
}
