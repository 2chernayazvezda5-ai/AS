package calculadora;

public class Calculadora {

    private static final String MSG_OPERACAO_INVALIDA = "Erro: operação inválida";
    private static final String MSG_DIVISAO_POR_ZERO = "Erro: divisão por zero";

    public String calc(int a, int b, String operador) {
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

    private int somar(int a, int b) {
        return a + b;
    }

    private int subtrair(int a, int b) {
        return a - b;
    }

    private int multiplicar(int a, int b) {
        return a * b;
    }

    private String dividir(int dividendo, int divisor) {
        if (divisor == 0) {
            return MSG_DIVISAO_POR_ZERO;
        }
        return String.valueOf((double) dividendo / divisor);
    }
}
