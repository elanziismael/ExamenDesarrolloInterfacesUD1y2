/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author elanz
 */
public class LogicaCiudad {
    
   private static List<Ciudad> listaCiudades = new ArrayList<>();
   
   public static void añadirNombre(Ciudad ciudad){
   
       listaCiudades.add(ciudad);
       
   }
   
   public static List<Ciudad> listaCompleta(){
   
       return listaCiudades;
   
   }
    
}
