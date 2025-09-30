/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkginterface;

/**
 *
 * @author agude
 */
public class Lagarto extends AnimalVertebrado implements Reptil {

    public Lagarto(String Nombre, String Tipo) {
        super(Nombre, Tipo);
    }
    
    @Override
    public void caminar(){
        System.out.println("Soy "+Nombre+" Y camino en 4 patas");

    }
    @Override
    public void nadar(){
        System.out.println(Nombre+" Puedo nadar");

    }
    @Override
    public void RespiranAire(){
        System.out.println(Nombre+" Respiro aire puro");

    }
}


