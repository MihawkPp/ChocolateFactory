/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg15.pkg09.pkg2025;

/**
 *
 * @author Patro
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Hora de probar la fabrica de chocolateeee");
        Boiler boiler = Boiler.crearMyClass();
        
        System.out.println("Probemos si se pueden crear dos boilers");
        Boiler boiler2 = Boiler.crearMyClass();
        
        boiler2.llenarBoiler(boiler2); // probamos llenar el boiler y validar que no se pueda volver a llenar si no está vacio
        boiler.llenarBoiler(boiler);
        
        boiler.iniciarBoiler(boiler);// probamos iniciar el boiler y validar que no se pueda volver a iniciar si la resistencia está encendida
        boiler.iniciarBoiler(boiler);
        
        boiler.vaciarBoiler(boiler); // probamos vaciar el boiler y validar que no se pueda volver a vaciar si no está lleno y con la resistencia encendida
        boiler.vaciarBoiler(boiler);
        
        // probamos que se pueda repetir el proceso sin problemas
        boiler.llenarBoiler(boiler);
        boiler.llenarBoiler(boiler);
        boiler.iniciarBoiler(boiler);
        boiler.iniciarBoiler(boiler);
        boiler.vaciarBoiler(boiler);
        boiler.vaciarBoiler(boiler);
    }
    
}
