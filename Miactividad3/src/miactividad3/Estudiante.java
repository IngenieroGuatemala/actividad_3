/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miactividad3;

/**
 *
 * @author excal
 */
public class Estudiante extends Persona {
    private int carnet;
    
    public Estudiante (){
    /*mi costructor vacio*/
    }
    public Estudiante(int id,int telefono,int genero,String nit
    ,String nombre, String apellido,String direccion,String fecha_nacimiento,int carnet){
     super(id,telefono,genero,nit,nombre,apellido,direccion,fecha_nacimiento);
     this.carnet = carnet;
     
    
    }

    public int getCarnet() {
        return carnet;
    }

    public void setCarnet(int carnet) {
        this.carnet = carnet;
    }
    
    
    
    
}
