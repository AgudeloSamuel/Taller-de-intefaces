/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkginterface;

/**
 *
 * @author agude
 */
public class AnimalVertebrado {
    
    String Nombre;
    String Tipo;
 

    public AnimalVertebrado(String Nombre, String Tipo) {
        this.Nombre = Nombre;
        this.Tipo=Tipo;

    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }


    
    public void tipo(){
        System.out.println("El tipo de animal es "+ getTipo()+" Y mi nombre es "+getNombre());
        
    }

    
    
    
    
    
}
