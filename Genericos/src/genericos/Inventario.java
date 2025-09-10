/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package genericos;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author martinmenchaca
 */
public class Inventario<T extends MaterDigital> {
    public List<T> materiales = new ArrayList<>();
    
    public void Agregar(T material){
        materiales.add(material);
        
    }
    
    public void mostrarInventario(){
        for(T m:materiales){
            m.ShowInfo();
        }
    }

    void Agregar(Revista rev) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
