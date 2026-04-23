
package org.miguelguzman.system;
import org.miguelguzman.model.Gato;
import org.miguelguzman.model.perro;

/**
 *
 * @author informatica
 */
public class Principal {
    //main
    public static void main(String[] args) {
        //sout
        System.out.println("Hola Mundo esoty en Kinal");
        // Probar al Perro
    perro perro = new perro();
    perro.setNombre("Chuleta");
    System.out.println("El nombre del perro: " + perro.getNombre());
    perro.traerPelota();
    
    System.out.println("-------------------GATO-------------------");
    
    // Probar al Gato
    Gato gato = new Gato();
    gato.setNombre("Minino");
    gato.arañazo();
}
    }

