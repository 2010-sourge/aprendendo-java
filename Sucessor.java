package faccat.Jailson;

import java.util.Scanner;

public class Sucessor {
    static void main() {


        Scanner sc = new Scanner(System.in);
        System.out.println("Pograma sucessor:");
        System.out.println("Digite um valor para saber seu sucessor");
        int numero = sc.nextInt();
        int sucessor = numero + 1 ;

        System.out.println("O sucessor do numero digitado é:" + sucessor);
        sc.close();
    }
}
