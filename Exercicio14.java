package flamingo.aprendendo.basico.exercicios.estruturacondicionais;

public class Exercicio14 {
    static void main() {
        boolean emailCorreto = true;
        boolean senhaCorreta = true;
        String resultado;

        if (emailCorreto && senhaCorreta) {
            resultado = "Login confirmado";
        }else{
            resultado = "Senha ou email invalido";
        }
        System.out.println(resultado);
    }
}
