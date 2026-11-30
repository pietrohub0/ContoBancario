package es30nov;

public class ContoBancarioTest {

    public static void main(String[] args) {

        ContoBancario conto = new ContoBancario();

        conto.saldo = 1000;

        System.out.println("Saldo iniziale: " + conto.saldo);

        conto.versamento(500);

        System.out.println("Dopo il versamento: " + conto.saldo);

        conto.prelievo(200);

        System.out.println("Dopo il prelievo: " + conto.saldo);

        double interessi = conto.saldo * 3 / 100;

        conto.saldo = conto.saldo + interessi;

        System.out.println("Saldo finale con interessi: " + conto.saldo);

    }
}