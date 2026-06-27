package calculator;

public class Calculator {

    public static Double sum(double[] numeros){
        double resultado = 0;

        for (int i = 0; i < numeros.length; i++) {
            resultado += numeros[i];
        }
        return resultado;
    }

    public static Double rest(double[] numeros){
        double resultado = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            resultado -= numeros[i];
        }
        return resultado;
    }

    public static Double multi(double[] numeros){
        double resultado = 1;

        for (int i = 0; i < numeros.length; i++) {
            resultado *= numeros[i];
        }
        return resultado;
    }

    public static Double div(double[] numeros){
        double resultado = numeros[0];

            for (int i = 0; i < numeros.length; i++) {
                resultado /= numeros[i];
            }
            return resultado;
    }
}
