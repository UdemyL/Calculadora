package cli;

import calculator.Calculator;

public class Vista {

    public static void Menu(){
        int option = 1;
        while (option != 0){
            CLI.sendOutput(
                    "\n=== CALCULADORA ===" +
                            "\n1 - Realizar operación" +
                            "\n0 - Salir" +
                            "\n\nSolo se permite un tipo de operación a la vez" +
                            "\nElige una opción: "
            );
            try {
                option = Integer.parseInt(CLI.readInput());
                switch (option){
                    case 1:
                        Operacion();
                        break;
                    case 0:
                        System.exit(0);
                        break;
                    default:
                        CLI.sendOutput("Valor no válido");

                }
            }catch (NumberFormatException e){
                CLI.sendOutput("El valor debe ser numerico");
            }
        }
    }

    private static void Operacion() {
        CLI.sendOutput("Introduce la operación (ej: 3 + 3 + 2):");
        String input = CLI.readInput();

        char op = Parser.detectOp(input);
        double[] numeros = Parser.extractNumber(input, op);

        try {
            double resultado = switch (op) {
                case '+' -> Calculator.sum(numeros);
                case '-' -> Calculator.rest(numeros);
                case '*' -> Calculator.multi(numeros);
                case '/' -> Calculator.div(numeros);
                default -> throw new IllegalArgumentException("Operación no válida");
            };
            CLI.sendOutput("Resultado: " + resultado);
        }catch (NumberFormatException e){
            CLI.sendOutput("Operación no válida");
        }
    }
}
