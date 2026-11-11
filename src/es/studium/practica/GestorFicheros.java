package es.studium.practica;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Se encarga de la persistencia: guarda y recupera listas de la compra
 * en ficheros de texto (.txt). Cada lista se guarda en un fichero con su
 * mismo nombre, por ejemplo: Mercadona.txt
 *
 * Formato de cada línea del fichero:  descripcion;cantidad;unidad
 */
public class GestorFicheros
{
    private static final String SEPARADOR = ";";
    private static final String EXTENSION = ".txt";

    // Guarda todos los artículos de la lista en <nombreLista>.txt
    public static void guardarLista(ListaDeLaCompra lista)
    {
        File fichero = new File(lista.getNombreLista() + EXTENSION);
        try
        {
            FileWriter fw = new FileWriter(fichero);
            BufferedWriter bw = new BufferedWriter(fw);
            for (ArticuloAComprar articulo : lista.getArticulos())
            {
                bw.write(articulo.getDescripcion() + SEPARADOR
                        + articulo.getCantidad() + SEPARADOR
                        + articulo.getUnidad());
                bw.newLine();
            }
            bw.close();
            fw.close();
            System.out.println("Lista guardada en " + fichero.getName());
        }
        catch (IOException ex)
        {
            System.err.println("Se ha producido un ERROR al guardar: " + ex.getMessage());
        }
    }

    // Lee <nombreLista>.txt y devuelve una lista con sus artículos
    public static ListaDeLaCompra cargarLista(String nombreLista)
    {
        ListaDeLaCompra lista = new ListaDeLaCompra();
        lista.setNombreLista(nombreLista);

        File fichero = new File(nombreLista + EXTENSION);
        if (!fichero.exists())
        {
            System.err.println("No existe el fichero " + fichero.getName());
            return lista;
        }

        try
        {
            FileReader fr = new FileReader(fichero);
            BufferedReader br = new BufferedReader(fr);
            String linea;
            while ((linea = br.readLine()) != null)
            {
                String[] partes = linea.split(SEPARADOR);
                if (partes.length == 3)
                {
                    String descripcion = partes[0];
                    int cantidad = Integer.parseInt(partes[1]);
                    String unidad = partes[2];
                    lista.agregarProductoAComprar(new ArticuloAComprar(descripcion, cantidad, unidad));
                }
            }
            br.close();
            fr.close();
        }
        catch (IOException ex)
        {
            System.err.println("Se ha producido un ERROR al leer: " + ex.getMessage());
        }
        catch (NumberFormatException ex)
        {
            System.err.println("El fichero tiene una cantidad no válida: " + ex.getMessage());
        }
        return lista;
    }
}