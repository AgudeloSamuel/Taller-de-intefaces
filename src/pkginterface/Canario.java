/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkginterface;

/**
 *
 * @author agude
 */
public class Canario extends AnimalVertebrado implements Ave{

    public Canario(String Nombre, String Tipo) {
        super(Nombre, Tipo);
    }
    
    
    @Override
    public void volar(){
        System.out.println("Soy "+Nombre+" Puedo volar");
        
    }
    
    @Override
    public void RespiranAire(){
        System.out.println(Nombre+" Respiro aire Puro");
    }
    

}
