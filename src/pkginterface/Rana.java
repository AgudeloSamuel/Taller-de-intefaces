/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkginterface;

/**
 *
 * @author agude
 */
public class Rana extends AnimalVertebrado implements Anfibio{

    public Rana(String Nombre, String Tipo) {
        super(Nombre, Tipo);
    }
    
    @Override
    public void nadar(){
        System.out.println("Soy "+ Nombre+" Puedo nadar");
    
    }
    @Override
    public void RespiranAire() {
        System.out.println(Nombre+" Puedo resparar aire puro");
    
    }
    
    @Override
    public void RespirarBajoAgua(){
        System.out.println(Nombre+" Puedo tambien respiara debajo del agua");
    
    }
    
    @Override
    public void caminar (){
        System.out.println(Nombre+" Camino en 4 patas");
    
    }
    
}