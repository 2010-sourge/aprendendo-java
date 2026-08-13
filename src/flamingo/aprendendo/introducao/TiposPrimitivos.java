package flamingo.aprendendo.introducao;

public class TiposPrimitivos {

     static void main(String[] args) {
        //byte : -127 a 128
        //short : -32.768 a 32.767
        //int : -2 bilhões a 2 bilhões
        //long : para numeros inteiros muito grande ( usa um l no final do numero)
        // float : precisão simples (usa f no final, ex 12.12f)
        //double: precisão dupla, sendo o padrão para decimais no java
        //char : guarda uma unica letra ou simbolo em formato unicode (ex: 'J')
        //boolean : guarda apenas dois valores: true (verdadeiro) false (falso)
        short idade = 18;
        int municipio = 2000000;
        long contaBancaria = 4554879645456L;
        float salario = 15000.10f;
        double salarioExtra = 25000.50;
        char primeiraLetraDoNome = 'J';
        boolean vaiEstudarNasFerias  = false;
        System.out.println("Minha idade é" + idade);
        System.out.println("São Paulo (SP): Mais de " + municipio + "milhões de pessoas");
        System.out.println("Minha conta bancaria daqui a 5 anos" + contaBancaria);
        System.out.println("Meu salario depois de estudar com o bigas é" + salario);
        System.out.println("PL caiu" + salarioExtra);
        System.out.println("Primeira letra do meu nome é" + primeiraLetraDoNome);
        System.out.println(vaiEstudarNasFerias);
    }
}
