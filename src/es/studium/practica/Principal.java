package es.studium.practica;

/**
 * Clase de prueba de la práctica del Tema 1.
 */
public class Principal
{
    public static void main(String[] args)
    {
        // 1) Creamos al menos 5 artículos
        ArticuloAComprar arroz = new ArticuloAComprar("Paquete de arroz de 1 Kg", 3, "Kg");
        ArticuloAComprar leche = new ArticuloAComprar("Brick de leche entera", 6, "L");
        ArticuloAComprar pan = new ArticuloAComprar("Barra de pan", 2, "U");
        ArticuloAComprar huevos = new ArticuloAComprar("Docena de huevos", 1, "U");
        ArticuloAComprar tomates = new ArticuloAComprar("Tomates de ensalada", 2, "Kg");
        ArticuloAComprar aceite = new ArticuloAComprar("Botella de aceite de oliva", 1, "L");

        // 2) Lista 1: usamos el constructor con nombre
        ListaDeLaCompra mercadona = new ListaDeLaCompra("Mercadona");
        mercadona.agregarProductoAComprar(arroz);
        mercadona.agregarProductoAComprar(leche);
        mercadona.agregarProductoAComprar(pan);
        mercadona.agregarProductoAComprar(huevos);

        // 3) Lista 2: usamos el constructor por defecto + setNombreLista
        ListaDeLaCompra lidl = new ListaDeLaCompra();
        lidl.setNombreLista("Lidl");
        lidl.agregarProductoAComprar(tomates);
        lidl.agregarProductoAComprar(aceite);
        lidl.agregarProductoAComprar(pan);

        // 4) Mostramos las listas ANTES de eliminar
        System.out.println("===== ANTES DE ELIMINAR =====");
        mostrarLista(mercadona);
        mostrarLista(lidl);

        // 5) Eliminamos algunos artículos
        mercadona.eliminarArticulo("Barra de pan");
        lidl.eliminarArticulo("Tomates de ensalada");
        lidl.eliminarArticulo("Artículo que no existe"); // no pasa nada

        // 6) Mostramos las listas DESPUÉS de eliminar
        System.out.println("===== DESPUÉS DE ELIMINAR =====");
        mostrarLista(mercadona);
        mostrarLista(lidl);

        // 7) Guardamos las listas en ficheros (Mercadona.txt y Lidl.txt)
        System.out.println("===== GUARDANDO EN FICHEROS =====");
        GestorFicheros.guardarLista(mercadona);
        GestorFicheros.guardarLista(lidl);

        // 8) Recuperamos desde fichero en objetos NUEVOS para comprobar la persistencia
        System.out.println();
        System.out.println("===== RECUPERADAS DESDE FICHERO =====");
        ListaDeLaCompra mercadonaFichero = GestorFicheros.cargarLista("Mercadona");
        ListaDeLaCompra lidlFichero = GestorFicheros.cargarLista("Lidl");
        mostrarLista(mercadonaFichero);
        mostrarLista(lidlFichero);
    }

    // Muestra por consola el nombre de la lista y sus artículos
    private static void mostrarLista(ListaDeLaCompra lista)
    {
        System.out.println("Lista: " + lista.getNombreLista());
        if (lista.getArticulos().isEmpty())
        {
            System.out.println("  (lista vacía)");
        }
        for (ArticuloAComprar articulo : lista.getArticulos())
        {
            System.out.println("  - " + articulo);
        }
        System.out.println();
    }
}