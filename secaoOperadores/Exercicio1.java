package secaoOperadores;

public class Exercicio1 {
    /* public static void main (String[] args){
        int ultimasenha = 10;

        System.out.println("Senha: " + ++ultimasenha);
        System.out.println("Senha: " + ++ultimasenha);
        System.out.println("Senha: " + ++ultimasenha);
        System.out.println("Última Senha gerada: " + ultimasenha);
    } */

    public static void main (String[] args){
        int contadorDeProdutos = 0;

        System.out.println("Produto Número: " + contadorDeProdutos++);
        System.out.println("Produto Número: " + contadorDeProdutos++);
        System.out.println("Produto Número: " + contadorDeProdutos++);
        System.out.println("Produtos que passaram: " + contadorDeProdutos);
    }
}
