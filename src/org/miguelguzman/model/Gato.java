
package org.miguelguzman.model;

public class Gato extends Animal {
  
    private double largoGarras;
    
    public void arañazo(){
        
        System.out.println("El gato " + super.getNombre() + " ha arañado");
    }
    
    // set get
    
    public double getLargoGarras(){
        return this.largoGarras;
    }

    public void setLargoGarras(double largoGarras){
        this.largoGarras = largoGarras;
    }

    public void setNombre(String minino) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}