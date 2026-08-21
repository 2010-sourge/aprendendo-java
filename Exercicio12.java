package flamingo.aprendendo.basico.exercicios.estruturacondicionais;

public class Exercicio12 {
    static void main() {
        byte alunoAprovado = 5;
        String resultado;

        if(alunoAprovado >= 7) {
            resultado = "Voce foi aprovado";
        }else{
            resultado = "Voce foi reprovado";
        }
        System.out.println(resultado);
    }
}
