/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package peaje;
import java.util.ArrayList;
/**
 *
 * @author Formacion
 */public class ESTPEAJE {  

    private String nombre;
    private String departamento;
    private int totalPeaje;

    private ArrayList<Vehiculo> vehiculos;

    public ESTPEAJE(String nombre, String departamento){
        this.nombre = nombre;
        this.departamento = departamento;
        totalPeaje = 0;
        vehiculos = new ArrayList<>();
    }

    public void cobrarPeaje(Vehiculo vehiculo){

        vehiculos.add(vehiculo);

        int valorPeaje = vehiculo.calcularPeaje();

        totalPeaje = totalPeaje + valorPeaje;

        System.out.println("Placa: " + vehiculo.getPlaca());
        System.out.println("Valor del peaje: $" + valorPeaje);
      
    }

    public void mostrarResultados(){

        System.out.println("Nombre del peaje: " + nombre);
        System.out.println("Departamento: " + departamento);

        System.out.println("Vehiculos que pasaron:");

        for(int i = 0; i < vehiculos.size(); i++){

            Vehiculo vehiculo = vehiculos.get(i);

        System.out.println("Placa: " + vehiculo.getPlaca());
        System.out.println("Valor pagado: $" + vehiculo.calcularPeaje());
        }
        System.out.println("Total peajes recolectados: $" + totalPeaje);
    }
}
