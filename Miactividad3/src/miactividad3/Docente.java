/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miactividad3;
import java.awt.HeadlessException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author excal
 */
public class Docente extends Persona {
    private String codigo;
    private float salario;
    private int  id_profesion;
    public Docente(){
    // costructor vacio
    }
    public Docente(int id,int telefono,int genero,String nit
    ,String nombre, String apellido,String direccion,String fecha_nacimiento,String codigo,float salario,int id_profesion){
     super(id,telefono,genero,nit,nombre,apellido,direccion,fecha_nacimiento);
        
     this.codigo =  codigo ;
     this.salario = salario;
     this.id_profesion = id_profesion;
    
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }

    public int getId_profesion() {
        return id_profesion;
    }

    public void setId_profesion(int id_profesion) {
        this.id_profesion = id_profesion;
    }
    Conexion cn ;
  /*  public void crear(){
    
       try{
          PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "INSERT INTO docente(id,nit,nombres,apellidos,direccion,telefono,fecha_nacimiento,genero,codigo,salario,id_profesion) VALUES(?,?,?,?,?,?,?,?,?,?)";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setString(1, getCodigo());
          parametro.setString(2, getNombres());
          parametro.setString(3, getApellidos());
          parametro.setString(4, getDireccion());
          parametro.setString(5, getTelefono());
          parametro.setString(6, getFecha_nacimiento());
          parametro.setInt(7, getId_puesto());
          int executar = parametro.executeUpdate();
          System.out.println("Se inserto " + Integer.toString(executar)  + " Registo");
      //   cn.cerrar_conexion();
          
      }catch(SQLException ex){
          System.out.println("Error: " + ex.getMessage());
      }
      
      
  }*/
    
    @Override
    public void crear(){
        try{
          PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "INSERT INTO docente(id, telefono, genero, nit,nombres, apellidos, direccion,fecha_nacimiento, codigo, salario, id_profesion) VALUES(?,?,?,?,?,?,?,?,?,?,?)";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setInt(1,getId());
          parametro.setInt(2,getTelefono());
          parametro.setString(3,String.valueOf(getGenero()));
          parametro.setString(4,String.valueOf(getNit()));
          parametro.setString(5, getNombre());
          parametro.setString(6, getApellido());
          parametro.setString(7, getDireccion());
          parametro.setString(8, getFecha_nacimiento());
          parametro.setString(9, getCodigo());
          parametro.setInt(10, (int) getSalario());
          parametro.setInt(11,  getId_profesion());
          int executar = parametro.executeUpdate();
          System.out.println("Se inserto " + Integer.toString(executar)  + " Registo");
      //   cn.cerrar_conexion();
          
      }catch(SQLException ex){
          System.out.println("Error: " + ex.getMessage());
      }
      
      
  }
     /*   public void actualizar(){
        try {
            String codoriginal=getCodigo();
             PreparedStatement parametro;
             String query  ="update  docente set "
                     + "id=?, telefono=?, genero=?, nit=?,nombres=?, apellidos=?, direccion=?,fecha_nacimiento=?, codigo=?, salario=?, id_profesion=? "+
                     "where codigo= ?";    
             cn = new Conexion();
             cn.abrir_conexion();

             parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
             parametro.setInt(1, getId());
             parametro.setInt(2, getTelefono());
             parametro.setInt(3, getGenero());
            parametro.setString(4, getNit());
            parametro.setString(5, getNombre());
            parametro.setString(6, getApellido());
            parametro.setString(7, getDireccion());
            parametro.setString(8, getFecha_nacimiento());
            parametro.setString(9, getCodigo());
            parametro.setFloat(10, getSalario());
            parametro.setInt(11, getId_profesion());
            parametro.setString(12,codoriginal);


             int executar = parametro.executeUpdate();
             cn.cerrar_conexion();
            JOptionPane.showMessageDialog(null,Integer.toString(executar)+ "Registro Actualizado","agregar", JOptionPane.INFORMATION_MESSAGE);
         }catch ( HeadlessException | SQLException ex){
             System.out.println("error "+ ex.getMessage() );
         }
  
  };*/
    
public void actualizar(int idOriginal) {
    try {
        PreparedStatement parametro;
        String query = "UPDATE docente SET "
                + "id=?, telefono=?, genero=?, nit=?, nombres=?, apellidos=?, direccion=?, fecha_nacimiento=?, codigo=?, salario=?, id_profesion=? "
                + "WHERE id=?";

        cn = new Conexion();
        cn.abrir_conexion();

        parametro = cn.conexionBD.prepareStatement(query);
        parametro.setInt(1, getId());
        parametro.setInt(2, getTelefono());
        parametro.setInt(3, getGenero());
        parametro.setString(4, getNit());
        parametro.setString(5, getNombre());
        parametro.setString(6, getApellido());
        parametro.setString(7, getDireccion());
        parametro.setString(8, getFecha_nacimiento());
        parametro.setString(9, getCodigo());
        parametro.setFloat(10, getSalario());
        parametro.setInt(11, getId_profesion());
        parametro.setInt(12, idOriginal);  // clave primaria

        int ejecutar = parametro.executeUpdate();
        cn.cerrar_conexion();

        JOptionPane.showMessageDialog(null, ejecutar + " Registro Actualizado", "Actualizar", JOptionPane.INFORMATION_MESSAGE);

    } catch (HeadlessException | SQLException ex) {
        System.out.println("error " + ex.getMessage());
    }
}


    
    
}
