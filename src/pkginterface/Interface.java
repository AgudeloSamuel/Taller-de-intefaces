/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkginterface;

/**
 *
 * @author agude
 */
public class Interface {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Perro perro=new Perro("Juan", "Mamifero");
        perro.tipo();
        perro.RespiranAire();
        perro.caminar();
       
        
        Humano humano=new Humano("Tomas","Mamifer");
        humano.tipo();
        humano.RespiranAire();
        humano.caminar();
        humano.habalr();
        
        Canario canario=new Canario("Samuel","Ave"); 
       canario.tipo();
       canario.volar();
       canario.RespiranAire();
       
       
       Lagarto lagarto=new Lagarto("Santiago" ,"Reptil");
       lagarto.caminar();
       lagarto.nadar();
       lagarto.RespiranAire();
       
       
       PezPlata pezplata=new PezPlata("Fernando","Pez");
       pezplata.nadar();
       pezplata.RespirarBajoAgua();
       
       
       Rana rana=new Rana("Alfredo", "Anfibio"); 
        rana.nadar();
        rana.RespiranAire();
        rana.RespirarBajoAgua();
        rana.caminar();
       
       
        
    }
    
}
