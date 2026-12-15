package TestesGerais;

public class TesteGeral2 {
    public static void main (String[]args){

    int contractNumber = 1047;
    int score1 = 599;
    int score2 = 320;
    double monthlyIncome = 3000.0;
    double installment = 600.0;
    boolean hasCollateral = false;
    int firstDueMonth = 3;
    double averageScore = (score1 + score2) / 2.0;
    
    String analyst = (contractNumber % 2 == 0) ? "Analista A"  : "Analista B";
    
    int riskLevel;
    if (averageScore >= 800.0){
        riskLevel = 1;
    }
    else if (averageScore < 800.0 && averageScore >= 700.0){
        riskLevel = 2;
    }
    else if (averageScore < 700.0 && averageScore >= 600.0){
        riskLevel = 3;
    }
    else if (averageScore < 600.0 && averageScore >= 500.0){
        riskLevel = 4;
    }
    else {
        riskLevel = 5;
    }
     
    System.out.println(riskLevel);

    String riskDescription;
    switch (riskLevel){
        case 1 -> riskDescription = "Risco Muito Baixo";
        case 2 -> riskDescription = "Risco Baixo";
        case 3 -> riskDescription = "Risco Moderado";
        case 4 -> riskDescription = "Risco Alto";
        case 5 -> riskDescription = "Risco Muito ALto";
        default -> riskDescription = "Inválido";
    }
    System.out.println(riskDescription);
 //falta acabar
    }
    
}
