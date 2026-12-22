package vic.infraestructura;

import vic.dominio.Servicio;

import java.util.List;
import java.util.ArrayList;

import java.nio.file.Path;
import java.nio.file.Files;

import com.google.gson.*;

import vic.infraestructura.ServicioRepositorio;

public class ServicioRepositorioJSON implements ServicioRepositorio {
  // Atributos
  private String nombreArchivo;
  // Constructor
  public ServicioRepositorioJSON(String nombreArchivo){
    this.nombreArchivo = nombreArchivo;
   }
  // Métodos
  @Override 
  public List<Servicio> getAll(){
   try{
    String contenido = Files.readString(Path.of(nombreArchivo));
    JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
    List<Servicio> lista = new ArrayList<>();

    for(JsonElement fila : datos){
      JsonObject campos = fila.getAsJsonObject();
	       
      String codigo = campos.get("codigo").getAsString();
      String nombre = campos.get("nombre").getAsString();
      String proveedor = campos.get("proveedor").getAsString();

      Servicio servicio = new Servicio(codigo, nombre, proveedor);  
      lista.add(servicio);              
    }
    return lista;
   }
   catch (Exception e){
     throw new RuntimeException("Error lectura archivo JSON: ",e);
   }
 }
}