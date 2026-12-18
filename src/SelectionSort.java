import java.util.Arrays;

public class SelectionSort {

    /**
     * Ordena una copia del arreglo de forma ascendente mediante Selection Sort,
     * contabilizando las comparaciones e intercambios reales efectuados.
     */
    public MetricasOrdenamiento ordenar(int[] original) {
        int[] datos = Arrays.copyOf(original, original.length);
        int n = datos.length;
        int comparaciones = 0;
        int intercambios = 0;

        for (int i = 0; i < n - 1; i++) {
            int indiceMin = i;
            for (int j = i + 1; j < n; j++) {
                comparaciones++;
                if (datos[j] < datos[indiceMin]) {
                    indiceMin = j;
                }
            }
            if (indiceMin != i) {
                int temp = datos[i];
                datos[i] = datos[indiceMin];
                datos[indiceMin] = temp;
                intercambios++;
            }
        }
        return new MetricasOrdenamiento(datos, comparaciones, intercambios);
    }
}
