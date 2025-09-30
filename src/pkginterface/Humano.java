/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkginterface;

/**
 *
 * @author agude
 */
public class Humano extends AnimalVertebrado implements Mamifero {

    public Humano(String Nombre, String Tipo) {
        super(Nombre, Tipo);
    }
    
    @Override
    public void RespiranAire(){
        System.out.println("Soy "+Nombre+" respiro aire puro"); 
        
    }
    
    @Override
    public void caminar(){
        System.out.println(Nombre+" Tambien camino en 2 patas");
    }
    
    public void habalr(){
        System.out.println(Nombre+"Yo soy un mamifero avanzado puedo habalr");
    }

    
    


    
    
}
