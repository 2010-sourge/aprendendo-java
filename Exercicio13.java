package flamingo.aprendendo.basico.exercicios.estruturacondicionais;

public class Exercicio13 {
    static void main() {
    short saldo = 200;
    short valorProduto = 150;
    String resultado;

    if (saldo > valorProduto) {
        resultado = "Compra aprovada";
    }else{
        resultado = "Saldo insulficiente";
    }
        System.out.println(resultado);
    }
}
