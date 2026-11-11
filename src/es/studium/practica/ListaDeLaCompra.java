package es.studium.practica;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Representa una lista de la compra para una tienda concreta.
 */
public class ListaDeLaCompra
{
    // Atributos
    private String nombreLista;
    private List<ArticuloAComprar> articulos;

    // Constructor por defecto
    public ListaDeLaCompra()
    {
        this.nombreLista = "";
        this.articulos = new ArrayList<>();
    }

    // Constructor que recibe el nombre de la lista
    public ListaDeLaCompra(String nombreLista)
    {
        this.nombreLista = nombreLista;
        this.articulos = new ArrayList<>();
    }

    public String getNombreLista()
    {
        return nombreLista;
    }

    public void setNombreLista(String nombreLista)
    {
        this.nombreLista = nombreLista;
    }

    // Añade un artículo a la lista
    public void agregarProductoAComprar(ArticuloAComprar articulo)
    {
        if (articulo != null)
        {
            articulos.add(articulo);
        }
    }

    // Elimina el artículo cuya descripción coincida con la recibida.
    // Si la lista está vacía o no existe el artículo, no pasa nada.
    public void eliminarArticulo(String descripcionArticulo)
    {
        Iterator<ArticuloAComprar> it = articulos.iterator();
        while (it.hasNext())
        {
            ArticuloAComprar articulo = it.next();
            if (articulo.getDescripcion().equalsIgnoreCase(descripcionArticulo))
            {
                it.remove();
            }
        }
    }

    // Devuelve todos los artículos de la lista
    public List<ArticuloAComprar> getArticulos()
    {
        return articulos;
    }
}