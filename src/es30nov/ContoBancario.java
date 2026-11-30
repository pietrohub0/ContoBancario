package es30nov;

public class ContoBancario {

    double saldo;

    public void versamento(double importo) {
        saldo = saldo + importo;
    }

    public void prelievo(double importo) {
        saldo = saldo - importo;
    }

}