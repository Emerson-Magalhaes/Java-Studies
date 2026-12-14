package secaoFundamentos;
//Calculadora de área do retângulo

public class Exercicio2 {
    /*public static void main (String[] args){
        double altura = 25.0;
        double largura = 10.0;
        double area = altura * largura;
        double perimetro = 2 * (altura + largura );
        
        System.out.println("A área do retângulo em m2 é: " + area);
        System.out.println("O perimetro é: " + perimetro);
    }*/ 

        public static void main(String[] args) {
        int altura = 27;
        int largura = 9;
        double area = altura * largura;
        double perimetro = 2 * (altura + largura );
        double metadeDaArea = area/2;
        
        System.out.println("A área do retângulo em m2 é: " + area);
        System.out.println("O perimetro é: " + perimetro);
        System.out.println("A metade da área é: " + metadeDaArea);  
     }
}

