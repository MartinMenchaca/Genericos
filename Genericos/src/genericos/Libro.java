/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package genericos;

/**
 *
 * @author martinmenchaca
 */
public class Libro extends MaterDigital {
    
    public Libro(String titulo, String autor, int year){
        super(titulo, autor, year);
        
        
        
    }

    @Override
    public void ShowInfo() {
        System.out.println("Titulo: "+this.titulo+"Autor "+ this.autor+" Year: "+this.yearpublicacion);
    }
    
}
