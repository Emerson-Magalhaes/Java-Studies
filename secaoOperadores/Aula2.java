package secaoOperadores;

public class Aula2 {
    public static void main (String[] args){
       int a = 10;
       int b = 20;
       
       System.out.println(a == b); // igual
       System.out.println(a != b); //diferente
       System.out.println(a > b);  // maior que
       System.out.println(a < b);  //menor que
       System.out.println(a >= b); //maior ou igual
       System.out.println(a <= b); //menor ou igual

       //OPERADORES LÓGICOS:

       boolean c = true;

       System.out.println( a < b && c); //retorna verdadeiro apenas se ambos forem verdadeiros.
       System.out.println( a < b || c); //retorna se algum ou mais itens for verdadeiro.
       System.out.println(!c); //troca o valor da variável (true --> false).
    }
}
