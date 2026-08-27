package faccat.Jailson;

import java.util.Scanner;

public class Exercicio8 {
    static void main() {
        int eleitores, brancos, nulos, validos;
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o total de eleitores");
        eleitores = sc.nextInt();

        System.out.println("Digite o numero de votos brancos");
        brancos = sc.nextInt();

        System.out.println("Digite o numero de votos nulos");
        nulos = sc.nextInt();

        System.out.println("Digite o numero de validos");
        validos = sc.nextInt();

        int percentualBrancos = (brancos * 100) / eleitores;
        int percentualNulos= (nulos * 100) / eleitores;
        int percentualValidos = (validos * 100) /  eleitores;

        System.out.println("Percentual de votos brancos:" + percentualBrancos +"%" );
        System.out.println("Percentual de votos nulo:" + percentualNulos + "%");
        System.out.println("Percentual de votos validos" + percentualValidos + "%");


        sc. close();
    }
}
