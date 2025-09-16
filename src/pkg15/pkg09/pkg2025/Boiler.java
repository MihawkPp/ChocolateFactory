package pkg15.pkg09.pkg2025;

/**
 *
 * @author Patro
 */
public class Boiler {
    
    private static Boiler instance;
    private boolean vacio;
    private boolean resistenciaApagada; 
    
    private Boiler() {
        this.vacio = true;
        this.resistenciaApagada = true;
    }
    
    public static Boiler getInstance() {
        if (instance == null) {
            System.out.println("Se ha creado un boiler vacio con resistencia apagada\n");
            instance = new Boiler();
            return instance;
        }
        System.out.println("ya existe un boiler\n");
        return instance;
    }

    public void llenarBoiler() {
        if(this.vacio && this.resistenciaApagada) {
            this.vacio = false;
            System.out.println("Se ha llenado el boiler de la mezcla\n");
        } else {
            System.out.println("No cumple con los requisitos para llenar el booiler\n");
            if (!this.vacio) {
                System.out.println("El boiler ya está lleno");
            }
            if (!this.resistenciaApagada) {
                System.out.println("La resistencia está encendida");
            }
        }
    }
    
    public void iniciarBoiler() {
        if((!this.vacio) && this.resistenciaApagada) {
            System.out.println("Se ha iniciado el proceso de mezcla\n");
            this.resistenciaApagada = false;
        } else {
            System.out.println("No cumple con los requisitos para iniciar el proceso de mezcla\n");
            if (this.vacio) {
                System.out.println("   - El boiler está vacío");
            }
            if (!this.resistenciaApagada) {
                System.out.println("   - La resistencia ya está encendida");
            }
        }
    }
    
    public void vaciarBoiler() {
        if((!this.vacio) && (!this.resistenciaApagada)) {
            this.vacio = true;
            this.resistenciaApagada = true;
            System.out.println("Se ha vaciado el boiler\n");
        } else {
            System.out.println("No cumple con los requisitos para iniciar el proceso de mezcla\n");
            if (this.vacio) {
                System.out.println("   - El boiler ya está vacío");
            }
            if (this.resistenciaApagada) {
                System.out.println("   - La resistencia está apagada");
            }

        }
    }
    
}
