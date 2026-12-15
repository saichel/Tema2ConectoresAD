<<<<<<< HEAD


package sara.primercontacto_ddl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PrimerContacto_DDL {

    public static void main(String[] args) {
              
       try{
           //1 cargar Driver
               Class.forName("com.mysql.cj.jdbc.Driver");
               //2 Establecer la conexion
               Connection conexion = DriverManager.getConnection(
                    "jdbc:mysql://localhost/videojuegos", "root", "sara12");
               //3Preparar y ejecutar la consulta
               Statement sentencia=conexion.createStatement();
               String sql="CREATE TABLE  IF NOT EXISTS videojuegos("
                       + "id INT PRIMARY KEY AUTO_INCREMENT,"
                       + "titulo VARCHAR (100),"
                       + "genero VARCHAR (50 ),"
                       + "precio DOUBLE"
                       + ")";
               sentencia.executeUpdate(sql);
               System.out.println("Tabla videoJuegos creada correctamente");
               //INSERTAR 3 REGISTROS DE PRUEBA 
               sentencia.executeUpdate("INSERT INTO videojuegos(titulo,genero,precio) VALUES ("
                       + "'The Legend of Zelda', 'Aventura', 59.99),"
                       + "('Hollow Knight', 'Metroidvania', 14.99),"
                       + "('Elden Ring', 'RPG', 69.99)");
               System.out.println("Se ha introducido los registros correctamente");
               //CONSULTAR Y RECORRER LOS REGISTROS 
               ResultSet rs= sentencia.executeQuery("SELECT * FROM videojuegos"); 
               while(rs.next()){
               int id=rs.getInt("id");
               String titulo=rs.getString("titulo");
               String genero=rs.getString("genero");
               double precio =rs.getDouble("precio");
                   System.out.println(id+" | "+titulo+" | "+genero+" | "+precio+"€");
               }
               rs.close();
               sentencia.close();
               conexion.close();              
               
               
       } catch (SQLException ex) {
           ex.printStackTrace();
        } catch (ClassNotFoundException ex) {
          ex.printStackTrace();
        }
=======
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package sara.primercontacto_ddl;

/**
 *
 * @author saram.jarqui
 */
public class PrimerContacto_DDL {

    public static void main(String[] args) {
        System.out.println("Hello World!");
>>>>>>> 1c37eba092897d7395b28d24307801a23bf01b61
    }
}
