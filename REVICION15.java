/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package revicion15;
import java.util.ArrayList;
/**
 *
 * @author LENOVO
 */
public class REVICION15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // REGISTRO DE ESTUDIANTES
        ArrayList<String> estudiantes = new ArrayList<>();
        estudiantes.add("Lslie Rueda");
        estudiantes.add("Dome Tinizaray");
        estudiantes.add("Dylan Rueda");
        for (String estudiante : estudiantes){
            System.out.println("-"+ estudiante);
            
        }
       estudiantes.add("Ana infante"); 
       System.out.println("se agrega un estudiante");
       for (String estudiante : estudiantes){
           System.out.println("-"+ estudiante);
           
       }
    }
    
}
