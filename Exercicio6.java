package faccat.Jailson;

import java.util.Scanner;

public class Exercicio6 {
    static void main() {
      double altura, base, area;
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a base do retangulo" );
        base = sc.nextDouble();

        System.out.println("Digite a altura do retangulo");
        altura = sc.nextDouble();

        area = base * altura;

        System.out.printf("A area do retangulo = %.2f", area);
        sc.close();
    }
}
