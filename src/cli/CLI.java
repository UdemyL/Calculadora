package cli;

import java.util.Scanner;

public class CLI {
    static Scanner sc = new Scanner(System.in);

    public static void sendOutput(String texto){
        System.out.println(texto);
    }

    public static String readInput() {
        return sc.nextLine();
    }
}
