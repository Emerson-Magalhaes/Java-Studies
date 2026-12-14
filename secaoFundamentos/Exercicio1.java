package secaoFundamentos;
// Controle de Estoque Padaria

public class Exercicio1{
    // public static void main (String[] args){
    //    int QuantidadeDeFarinha = 10;
    //    int QuantidadeDeAcucar = 5;
    //    int Bolo = (QuantidadeDeFarinha % 3 * 3);
    //    System.out.println(QuantidadeDeFarinha);
    //    System.out.println(QuantidadeDeAcucar);
    //    System.out.println("A quantidade total de Farinha e Açúcar respectivamente é " + QuantidadeDeFarinha + ","
    //        + QuantidadeDeAcucar);
    //    System.out.println("A quantidade de bolos que se pode fazer com a farinha disponivel é: " + Bolo);
    //    System.out.println("a quantidade restante de farinha é: " + QuantidadeDeFarinha % Bolo);
    //}
    
    public static void main (String[] args){
        int farinha = 18;
        int acucar = 11;
        int farinhaporbolo = 3;
        
        int bolos = farinha / farinhaporbolo;
        int sobradafarinha = farinha % farinhaporbolo;
        double porcentagemdeacucar = acucar * 100 / farinha;

        System.out.println("Qntd. de Farinha: " + farinha);
        System.out.println("Qntd. de Açúcar: "+ acucar);
        System.out.println("Qntd. de Bolos: " + bolos);
        System.out.println("Porcentagem de Açúcar: " + porcentagemdeacucar);
        System.out.println("Qntd. Restante de Farinha: " + sobradafarinha);
    }
}