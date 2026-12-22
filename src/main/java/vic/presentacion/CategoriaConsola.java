package vic.presentacion;

import java.util.List;
import vic.dominio.Categoria;

public class CategoriaConsola implements CategoriaSalida {

    @Override
    public void show(List<Categoria> lista) {
        System.out.println("LISTA DE CATEGORIAS");
        int contador = 0;
        for (Categoria categoria : lista) {
            contador++;
            System.out.println(" " + contador + ": " + categoria.getCodigo() +
                               ": " + categoria.getNombre() +
                               " - " + categoria.getDescripcion());
        }
    }
}
