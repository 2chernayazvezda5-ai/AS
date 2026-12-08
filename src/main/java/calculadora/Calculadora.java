package calculadora;

public class Calculadora {

    public String calc(int a, int b, String op) {
        if (op == null) {
            return "Erro: operação inválida";
        }
        if (op.equals("+")) {
            return String.valueOf(a + b);
        } else if (op.equals("-")) {
            return String.valueOf(a - b);
        } else if (op.equals("*")) {
            return String.valueOf(a * b);
        } else if (op.equals("/")) {
            if (b == 0) {
                return "Erro: divisão por zero";
            } else {
                return String.valueOf((double) a / b);
            }
        } else {
            return "Erro: operação inválida";
        }
    }
}
