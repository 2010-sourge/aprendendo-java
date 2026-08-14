package flamingo.aprendendo.basico;

public class OperadoresParte03 {
    static void main() {
        /*
        * & AND -> E
        * || OR ->
        * ! NOT -> NÃO
        * */

        byte idade = 18;
        boolean isCNH = true;

        boolean isEstaNaLeiParaDirigir = idade >= 18 && isCNH;

        System.out.println(isEstaNaLeiParaDirigir);
    }
}
