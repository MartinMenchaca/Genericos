/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package genericos;

/**
 *
 * @author martinmenchaca
 */
public class Genericos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Inventario<MaterDigital> inventario = new Inventario<>();
        Revista rev = new Revista("Forbes", "Alguien", 2025, "Alfosno");
        Libro libro = new Libro("La guerra de dos mundos", "Daniel zuniga",2026);
        
        inventario.Agregar(rev);
        inventario.Agregar(libro);
        
    }
    
}
