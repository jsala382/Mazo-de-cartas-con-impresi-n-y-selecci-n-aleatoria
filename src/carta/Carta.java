package carta;

public class Carta {
    private String palo;
    private int numero;

    public Carta(String paloConstructor, int numeroConstructor) {
        this.palo = paloConstructor;
        this.numero = numeroConstructor;
    }

    public void mostrarCarta(){
        System.out.println("numero de carta " + numero + " del palo " + palo );
    }
}
