/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkginterface;

/**
 *
 * @author agude
 */
public class PezPlata extends AnimalVertebrado implements Pez {

    public PezPlata(String Nombre, String Tipo) {
        super(Nombre, Tipo);
    }
    @Override
    public void nadar(){
        System.out.println("");
    
    }
    
    @Override
    public void RespirarBajoAgua(){
        System.out.println("");
    }
    
}
