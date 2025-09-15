/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg15.pkg09.pkg2025;

/**
 *
 * @author Patro
 */
public class Boiler {
    
    private static Boiler instance;
    private boolean vacio;
    private boolean resistenciaApagada; 
    
    private Boiler(boolean vacio, boolean resistenciaApagada) {
        this.vacio = vacio;
        this.resistenciaApagada = resistenciaApagada;
    }
    
    public static Boiler crearMyClass() {
        if (instance == null) {
            System.out.println("Se ha creado un boiler vacio con resistencia apagada\n");
            instance = new Boiler(true, true);
            return instance;
        }
        System.out.println("paila perrito no hicimos fue nada\n");
        return instance;
    }

    public void llenarBoiler(Boiler boiler) {
        if(boiler.vacio && boiler.resistenciaApagada) {
            boiler.vacio = false;
            System.out.println("Se ha llenado el boiler de la mezcla\n");
        } else {
            System.out.println("No cumple con los requisitos para llenar el booiler\n");
        }
    }
    
    public void iniciarBoiler(Boiler boiler) {
        if((!boiler.vacio) && boiler.resistenciaApagada) {
            System.out.println("Se ha iniciado el proceso de mezcla\n");
            boiler.resistenciaApagada = false;
        } else {
            System.out.println("No cumple con los requisitos para iniciar el proceso de mezcla\n");
        }
    }
    
    public void vaciarBoiler(Boiler boiler) {
        if((!boiler.vacio) && (!boiler.resistenciaApagada)) {
            boiler.vacio = true;
            boiler.resistenciaApagada = true;
            System.out.println("Se ha vaciado el boiler\n");
        } else {
            System.out.println("No cumple con los requisitos para vaciar el boiler\n");
        }
    }
    
}
