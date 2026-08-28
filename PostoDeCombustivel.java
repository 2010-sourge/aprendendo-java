package flamingo.aprendendo.basico.exercicioswitch;

import java.util.Scanner;

public class PostoDeCombustivel {
    static void main() {
        Scanner sc = new Scanner(System.in);

       byte tiposCombustiveis;
       double litros, preco;
        System.out.printf("""
                Qual o tipo de combustivel
                
                1) Gasolina
                2) Etanol 
                3) Diesel 
                 
                 """);
        tiposCombustiveis = sc.nextByte();

        switch (tiposCombustiveis) {
            case 1:
                System.out.println("Quantos de litro de gasolina voce deseja?");
                litros = sc.nextDouble();
                preco = litros * 5.89;

                System.out.printf("Preço total do combustivel é r$%f", preco);
                break;
            case 2:
                System.out.println("Quantos de litro de etanol voce deseja?");
                litros = sc.nextDouble();
                preco = litros * 3.99;

                System.out.printf("Preço total do combustivel é r$%f", preco);
                break;
            case 3:
                System.out.println("Quantos de litro de diesel voce deseja?");
                litros = sc.nextDouble();
                preco = litros * 6.19;

                System.out.printf("Preço total do combustivel é r$%f", preco);
                break;

            default:
                System.out.println("Não exeiste essa opção");
        }
        sc.close();
    }
}
