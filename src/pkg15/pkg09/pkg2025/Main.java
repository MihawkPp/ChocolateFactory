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
        Boiler boiler = Boiler.getInstance();
        
        System.out.println("Probemos si se pueden crear dos boilers");
        Boiler boiler2 = Boiler.getInstance();
        
        boiler.llenarBoiler(); // probamos llenar el boiler y validar que no se pueda volver a llenar si no está vacio
        boiler.llenarBoiler();
        
        boiler.iniciarBoiler();// probamos iniciar el boiler y validar que no se pueda volver a iniciar si la resistencia está encendida
        boiler.iniciarBoiler();
        
        boiler.vaciarBoiler(); // probamos vaciar el boiler y validar que no se pueda volver a vaciar si no está lleno y con la resistencia encendida
        boiler.vaciarBoiler();
        
        // probamos que se pueda repetir el proceso sin problemas
        boiler.llenarBoiler();
        boiler.llenarBoiler();
        boiler.iniciarBoiler();
        boiler.iniciarBoiler();
        boiler.vaciarBoiler();
        boiler.vaciarBoiler();
    }
    
}
