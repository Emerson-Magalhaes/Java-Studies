package TestesGerais;


public class TesteGeral1 {
    public static void main(String[] args) {
        int pecasProduzidas = 47;
        int pecasDefeituosas = 0;
        int pecasPorCaixa = 12;
        int metaDoTurno = 50;

        System.out.println("Peça num. " + ++pecasProduzidas );
        System.out.println("Peça num. " + ++pecasProduzidas );
        System.out.println("Peça num. " + ++pecasProduzidas );
        System.out.println("Produzidas até agora: " + pecasProduzidas );
        System.out.println(pecasDefeituosas++);
        System.out.println("Peças com defeito: " + pecasDefeituosas);


        System.out.println(pecasProduzidas += 5);
        System.out.println(pecasDefeituosas += 8    );

        int pecasBoas = pecasProduzidas - pecasDefeituosas;
        int caixasCompletas = pecasBoas / pecasPorCaixa;
        int pecasSobrando = pecasBoas % pecasPorCaixa;

        System.out.println("Caixas completas: " + caixasCompletas);
        System.out.println("Peças boas que sobraram: " + pecasSobrando);

        double taxaDefeito = pecasDefeituosas * 100.0 / pecasProduzidas;
        System.out.println("Taxa de Defeito: "+ String.format("%.2f",taxaDefeito) + "%");

        boolean bateuMeta = metaDoTurno <= pecasProduzidas;
        boolean turnoAprovado = (taxaDefeito <= 5.0 && bateuMeta);
        boolean precisaRevisao = taxaDefeito > 5.0 || pecasDefeituosas >= 10;

        System.out.println("A meta foi batida? " + bateuMeta);
        System.out.println("O turno foi aprovado? " + turnoAprovado);
        System.out.println("O turno precisa de revisão? "+ precisaRevisao);

        int conferencia = pecasBoas + pecasDefeituosas;
        System.out.println(conferencia);
        System.out.println("Total bruto de peças produzidas: " + conferencia);
        }
}
