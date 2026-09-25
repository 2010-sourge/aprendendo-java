package flamingo.aprendendo.intermediario.teste;

import flamingo.aprendendo.intermediario.dominio.Curso;

import java.util.Scanner;

public class CursoTeste01 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Curso curso = new Curso();

        System.out.println("Digite o nome do curso");
        String nome = sc.nextLine();
        curso.nome = nome;

        System.out.println("Digite quantos anos de duração");
        int duracaoAnos = Integer.parseInt(sc.nextLine());
        curso.duracaoAnos = duracaoAnos;

        System.out.println("Digite o valor da mensalidade");
        String mensalidade = sc.nextLine();
        curso.mensalidade = mensalidade;

        System.out.println("Digite o modelo do curso");
        String modelo = sc.nextLine();
        curso.modelo= modelo;

        System.out.println("Digite o turno do curso");
        String turno = sc.nextLine();
        curso.turno = turno;

        System.out.println(curso.nome);
        System.out.println(curso.duracaoAnos);
        System.out.println(curso.mensalidade);
        System.out.println(curso.modelo);
        System.out.println(curso.turno);
    }
}
