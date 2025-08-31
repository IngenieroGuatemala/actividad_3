/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miactividad3;

/**
 *
 * @author excal
 */
public class Persona {
    int id,telefono,genero;
    String nit,nombre,apellido,direccion,fecha_nacimiento;
    
    public Persona(){
    // este es mi constructor vacio
    }
    public Persona(int id,int telefono,int genero,String nit
    ,String nombre, String apellido,String direccion,String fecha_nacimiento ){
    /* este contructor llevara la informaicon */
    this.id = id;
    this.telefono = telefono;
    this.genero = genero;
    this.nit = nit;
    this.nombre = nombre;
    this.apellido = apellido;
    this.direccion = direccion;
    this.fecha_nacimiento = fecha_nacimiento;
    
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public int getGenero() {
        return genero;
    }

    public void setGenero(int genero) {
        this.genero = genero;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(String fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }
    /* en este apartado creare mis metodos */
    
    protected void crear (){}
    protected void leer(){}
    protected void actualizar(){}
    protected void borrar(){}
    
    
}
