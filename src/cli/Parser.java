package cli;

import java.util.regex.Pattern;

public class Parser {
    public static char detectOp(String input) {
        char op = 0;
        for (char c : input.toCharArray()) {
            if (c == '+' || c == '-' || c == '*' || c == '/') {
                if (op != 0 && op != c) {
                    throw new IllegalArgumentException("Solo se permite un tipo de operación");
                }
                op = c;
            }
        }
        if (op == 0) throw new IllegalArgumentException("No se encontró ninguna operación");
        return op;
    }

    public static double[] extractNumber(String input, char op) {
        String[] partes = input.split("\\s*" + Pattern.quote(String.valueOf(op)) + "\\s*");
        double[] numeros = new double[partes.length];
        for (int i = 0; i < partes.length; i++) {
            numeros[i] = Double.parseDouble(partes[i].trim());
        }
        return numeros;
    }
}