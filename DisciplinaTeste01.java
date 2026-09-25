package flamingo.aprendendo.intermediario.teste;

import flamingo.aprendendo.intermediario.dominio.Disciplina;

import java.util.Scanner;

public class DisciplinaTeste01 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Disciplina disciplina = new Disciplina();

        System.out.println("Digite o nome da disciplina");
        String nome = sc.nextLine();
        disciplina.nome = nome;

        System.out.println("Digite a carga horaria");
        int cargaHoraria = Integer.parseInt(sc.nextLine());
        disciplina.cargaHoraria = cargaHoraria;

        System.out.println("Digite o nome do professor");
        String nomeProfessor = sc.nextLine();
        disciplina.nomeProfessor = nomeProfessor;

        System.out.println("Digite o semestre");
        String semestre = sc.nextLine();
        disciplina.semestre = semestre;

        System.out.println(disciplina.nome);
        System.out.println(disciplina.cargaHoraria);
        System.out.println(disciplina.nomeProfessor);
        System.out.println(disciplina.semestre);
    }
}
