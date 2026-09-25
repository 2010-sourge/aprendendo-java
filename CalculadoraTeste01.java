package flamingo.aprendendo.intermediario.teste;

import flamingo.aprendendo.intermediario.dominio.Calculadora;

import java.util.Scanner;

public class CalculadoraTeste01 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();

        System.out.println("Digite o primeiro numero");
        int num1 = sc.nextInt();

        System.out.println("Digite o segundo numero");
        int num2 = sc.nextInt();

        calculadora.multiplicar(num1, num2);





    }
}
