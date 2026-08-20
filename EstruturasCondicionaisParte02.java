package flamingo.aprendendo.basico;

public class EstruturasCondicionaisParte02 {
    static void main() {
//        byte idade= 17;
//
//        if(idade >= 18) {
//            System.out.println("pode comprar bebida alcoolica");
//        }else{
//            System.out.println("Não pode comprar bebida alcoolica");
//        }

        byte idade = 16;
        String categoria;

        // <15 - Infantil
        // >= 15 && < 18 - Juvenil
        // >= 18 - Adulto

        if(idade <15) {
            categoria = "Categoria Infantil";
        }else if(idade <18) {
            categoria = "Categoria Juvenil";
        }else{
            categoria = "Categoria Adulto";

            System.out.println(categoria);
        }
    }
}
