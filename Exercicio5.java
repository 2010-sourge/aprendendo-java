package faccat.Jailson;

import java.util.Scanner;

public class Exercicio5 {


    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Programa antecessor:");
        System.out.println("Digite um valor para saber seu antecessor:");
        int numero = sc.nextInt();
        int antecessor = numero -1;

        System.out.println("O antecessor do numero digitado é:" + antecessor);
        sc.close();
    }
}
