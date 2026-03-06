/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package peaje;

/**
 *
 * @author Formacion
 */
public class Mostrar {

    public static void main(String[] args) {

        ESTPEAJE peaje = new ESTPEAJE("Peaje Norte", "Cauca");

        Carro carro = new Carro("KGC123");
        Moto moto = new Moto("LTO456");
        Camion camion = new Camion("WR3789", 4);
        peaje.cobrarPeaje(carro);
        peaje.cobrarPeaje(moto);
        peaje.cobrarPeaje(camion);
        peaje.mostrarResultados();
    }
}

