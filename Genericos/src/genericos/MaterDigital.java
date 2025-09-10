/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package genericos;

/**
 *
 * @author martinmenchaca
 */
public abstract class MaterDigital {
    
    String titulo;
    String autor;
    int yearpublicacion;
    
    public  MaterDigital(String titulo, String autor, int year){
        this.titulo = titulo;
        this.autor = autor;
        this.yearpublicacion = year;
        
    }
    public abstract void ShowInfo();
}
