package es.studium.practica;

/**
 * Representa un artículo de una tienda que queremos comprar.
 */
public class ArticuloAComprar
{
    // Atributos
    private String descripcion;
    private int cantidad;
    private String unidad;

    // Constructor por defecto
    public ArticuloAComprar()
    {
        this.descripcion = "";
        this.cantidad = 0;
        this.unidad = "";
    }

    // Constructor con parámetros
    public ArticuloAComprar(String descripcion, int cantidad, String unidad)
    {
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.unidad = unidad;
    }

    // Getters y setters
    public String getDescripcion()
    {
        return descripcion;
    }

    public void setDescripcion(String descripcion)
    {
        this.descripcion = descripcion;
    }

    public int getCantidad()
    {
        return cantidad;
    }

    public void setCantidad(int cantidad)
    {
        this.cantidad = cantidad;
    }

    public String getUnidad()
    {
        return unidad;
    }

    public void setUnidad(String unidad)
    {
        this.unidad = unidad;
    }

    // Para mostrar el artículo por consola de forma legible
    @Override
    public String toString()
    {
        return descripcion + " -> " + cantidad + " " + unidad;
    }
}