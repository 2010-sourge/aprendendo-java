package flamingo.aprendendo.basico.exercicioswitch;

import java.util.Scanner;

public class CardapioDeLanchonete {
    static void main() {
        Scanner sc = new Scanner(System.in);

        byte opcaoLanche;
        double quantidade, preco;
        System.out.printf("""
                Opcao de lanche
                
                1) Hamburguer
                2) Pizza
                3) Batata Frita
                4) Refrigerante
                5) Suco
                
                """);
        opcaoLanche = sc.nextByte();

        switch (opcaoLanche) {
            case 1:
                System.out.println("Quantos lanche voce deseja");
                quantidade = sc.nextByte();
                preco = quantidade * 25.00;

                System.out.printf("Preço total do lanche é r$%f", preco);
                break;
            case 2:
                System.out.println("Quantas pizza voce deseja");
                quantidade = sc.nextByte();
                preco = quantidade * 40.00;

                System.out.printf("Preço total da pizza é r$%f", preco);
                break;
            case 3:
                System.out.println("Quantas batata voce deseja");
                quantidade = sc.nextByte();
                preco = quantidade * 18.00;

                System.out.printf("Preço total da batata é r$%f", preco);
                break;
            case 4:
                System.out.println("Quantos refrigerantes voce deseja");
                quantidade = sc.nextByte();
                preco = quantidade * 8.00;

                System.out.printf("Preço total do refrigerante é r$%f", preco);
                break;
            case 5:
                System.out.println("Quantos sucos voce deseja");
                quantidade = sc.nextByte();
                preco = quantidade * 10.00;

                System.out.printf("Preço total do suco é r$%f", preco);
                break;
            default:
                System.out.println("Opção invalida");
        }
        sc.close();
    }
}
