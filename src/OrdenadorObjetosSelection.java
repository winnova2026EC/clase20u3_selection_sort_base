import java.util.Arrays;

public class OrdenadorObjetosSelection {

    /**
     * Ordena una copia del arreglo de productos de menor a mayor precio
     * utilizando el algoritmo Selection Sort.
     */
    public ProductoTienda[] ordenarPorPrecio(ProductoTienda[] original) {
        ProductoTienda[] datos = Arrays.copyOf(original, original.length);
        int n = datos.length;

        for (int i = 0; i < n - 1; i++) {
            int indiceMin = i;
            for (int j = i + 1; j < n; j++) {
                if (datos[j].getPrecio() < datos[indiceMin].getPrecio()) {
                    indiceMin = j;
                }
            }
            if (indiceMin != i) {
                ProductoTienda temp = datos[i];
                datos[i] = datos[indiceMin];
                datos[indiceMin] = temp;
            }
        }
        return datos;
    }
}
