package mazo;

import carta.Carta;

import java.util.Random;

public class Mazo {
    Carta[] cartas = new Carta[6];

    public Mazo() {
        cartas[0] = new Carta("Espadas", 1);
        cartas[1] = new Carta("Copas", 2);
        cartas[2] = new Carta("Oros", 3);
        cartas[3] = new Carta("Bastos", 4);
        cartas[4] = new Carta("Treboles", 5);
        cartas[5] = new Carta("Corazones", 6);
    }

    public void imprimirCatas() {
        System.out.println("Todas las cartas");
        for (Carta cartaImpresa : cartas) {
            cartaImpresa.mostrarCarta();
        }
    }

    public void mostrarCartasAlAzar(){
        Random cartaRandom = new Random();

        int indiceCarta = cartaRandom.nextInt(cartas.length);

        System.out.println("Carta al Azar");
        cartas[indiceCarta].mostrarCarta();
    }
}
