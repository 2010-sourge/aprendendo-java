package faccat.Jailson;

import java.util.Scanner;

public class Exercicio7 {
    static void main() {
       byte dias, meses, idade;
       int diasDeVida;
        Scanner sc= new Scanner(System.in);

        System.out.println("Digite a sua idade para saber quantos dias ja viveu:");
        idade = sc.nextByte();

        System.out.println("Digite os meses apos o mes de aniversario;");
        meses = sc.nextByte();

        System.out.println("Digite os dias adicionais:");
        dias = sc.nextByte();

       diasDeVida = (idade * 365) + (meses * 30) + dias;

        System.out.printf("Voce tem %d anos = %d dias de vida:", idade, diasDeVida);

        sc.close();
    }
}
