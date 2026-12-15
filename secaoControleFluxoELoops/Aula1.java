package secaoControleFluxoELoops;

public class Aula1 {
    public static void main(String[]args){
       int day = 3;
    
       switch (day){

        case 1 -> System.out.println("Segunda-Feira");
        case 2 -> System.out.println("Terça-Feira");
        case 3 -> System.out.println("Quarta-Feira");
        default -> System.out.println("Desconhecido");
       }
       
       String dia = "Quinta";
       String tipoDeDia = switch (dia){
        case "Segunda", "Terça", "Quarta", "Quinta", "Sexta" -> "Dia Útil";
        case "Sábado", "Domingo" -> "Fim de Semana";
        default -> "Desconhecido";
       };
       System.out.println(tipoDeDia);


    }       
}
