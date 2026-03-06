/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package peaje;

/**
 *
 * @author Formacion
 */

public class Camion extends Vehiculo{

    private int numEjes;

    public Camion(String placa, int numEjes){
        super(placa);
        this.numEjes = numEjes;
    }

    @Override
    public int calcularPeaje(){
        return numEjes * 5000;
    }
}

