package TestesGerais;

public class TesteGeral2 {
    public static void main(String[] args) {

        int contractNumber = 1047;
        int score1 = 820;
        int score2 = 800;
        double monthlyIncome = 3000.0;
        double installment = 600.0;
        boolean hasCollateral = false;
        int firstDueMonth = 3;

        String analyst = (contractNumber % 2 == 0) ? "Analista A" : "Analista B";

        double averageScore = (score1 + score2) / 2.0;

        int riskLevel;
        if (averageScore >= 800.0) {
            riskLevel = 1;
        } else if (averageScore >= 700.0) {
            riskLevel = 2;
        } else if (averageScore >= 600.0) {
            riskLevel = 3;
        } else if (averageScore >= 500.0) {
            riskLevel = 4;
        } else {
            riskLevel = 5;
        }

        String riskDescription;
        switch (riskLevel) {
            case 1 -> riskDescription = "Risco muito baixo";
            case 2 -> riskDescription = "Risco baixo";
            case 3 -> riskDescription = "Risco moderado";
            case 4 -> riskDescription = "Risco alto";
            case 5 -> riskDescription = "Risco muito alto";
            default -> riskDescription = "Nível inválido (deve estar entre 1 e 5)";
        }

        double incomeCommitment = installment * 100 / monthlyIncome;

        boolean approved;
        if ((averageScore >= 600.0 && incomeCommitment <= 30.0)
                || (hasCollateral && incomeCommitment <= 40.0)) {
            approved = true;
        } else {
            approved = false;
        }

        String creditResult = approved ? "APROVADO" : "NEGADO";

        System.out.println("=== Análise de crédito - contrato " + contractNumber + " ===");
        System.out.println("Responsável: " + analyst);
        System.out.println("Score médio: " + String.format("%.1f", averageScore));
        System.out.println("Nível de risco: " + riskLevel + " (" + riskDescription + ")");
        System.out.println("Comprometimento da renda: " + String.format("%.2f", incomeCommitment) + "%");
        System.out.println("Resultado: Crédito " + creditResult);

        if (approved) {

            String monthName;
            switch (firstDueMonth) {
                case 1:
                    monthName = "Janeiro";
                    break;
                case 2:
                    monthName = "Fevereiro";
                    break;
                case 3:
                    monthName = "Março";
                    break;
                case 4:
                    monthName = "Abril";
                    break;
                case 5:
                    monthName = "Maio";
                    break;
                case 6:
                    monthName = "Junho";
                    break;
                case 7:
                    monthName = "Julho";
                    break;
                case 8:
                    monthName = "Agosto";
                    break;
                case 9:
                    monthName = "Setembro";
                    break;
                case 10:
                    monthName = "Outubro";
                    break;
                case 11:
                    monthName = "Novembro";
                    break;
                case 12:
                    monthName = "Dezembro";
                    break;
                default:
                    monthName = "Inválido";
            }

            int daysInMonth = switch (monthName) {
                case "Janeiro", "Março", "Maio", "Julho", "Agosto", "Outubro", "Dezembro" -> 31;
                case "Abril", "Junho", "Setembro", "Novembro" -> 30;
                case "Fevereiro" -> 28;
                default -> 0;
            };

            if (daysInMonth == 0) {
                System.out.println("1º vencimento: Mês desconhecido");
            } else {
                System.out.println("1º vencimento: " + monthName + " (" + daysInMonth + " dias)");
            }
        }
    }
}