package vic.dominio;

public class Servicio
{
   // Definición de atributos
   private String codigo ;
   private String nombre;
   private String proveedor;

   // Método constructor
   public Servicio (String codigo, String nombre, String proveedor){
      this.codigo = codigo;
      this.nombre = nombre;
      this.proveedor = proveedor;
   }

   // Métodos para acceder a los atributos
   public String getCodigo(){
      return this.codigo;
   }

   public String getNombre(){
      return this.nombre;
   }

   public String getProveedor(){
      return this.proveedor;
   }
   

}