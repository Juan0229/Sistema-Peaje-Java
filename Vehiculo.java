/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package peaje;

/**
 *
 * @author Formacion
 */
public abstract class Vehiculo {

    protected String placa;

    public Vehiculo(String placa){
        this.placa = placa;
    }

    public String getPlaca(){
        return placa;
    }

    public abstract int calcularPeaje();
}