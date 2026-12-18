---
name: organizador-sorts-html
description: >-
  Construye un organizador gráfico HTML autocontenido que explica el código
  y los algoritmos Bubble Sort optimizado, Insertion Sort y Selection Sort en src/.
---

# Skill: Organizador Gráfico HTML de Algoritmos de Ordenamiento (EDA)

Esta skill guía al agente para analizar las implementaciones Java del proyecto en `src/` y generar un organizador gráfico HTML autocontenido (`organizador_sorts.html`) en la raíz del proyecto, enfocado en los algoritmos elementales de ordenamiento vistos en la Unidad 3 (Sesiones 19 y 20).

## Cuándo usar esta skill

Úsala cuando se solicite documentar, explicar o visualizar comparativamente los algoritmos **Bubble Sort optimizado**, **Insertion Sort** y **Selection Sort** implementados en el repositorio del curso de Estructuras de Datos y Algoritmos.

## Instrucciones paso a paso

### 1. Lectura y análisis del código fuente Java

Antes de redactar cualquier contenido, lee y analiza obligatoriamente los siguientes archivos en `src/`:

- `src/BubbleSortOptimizado.java`
- `src/InsertionSort.java`
- `src/SelectionSort.java`
- `src/OrdenadorObjetosSelection.java`

Complementa el análisis revisando las clases de soporte (`src/MetricasOrdenamiento.java`, `src/ProductoTienda.java`, `src/ComparadorEscenarios.java`, `src/VerificadorEstabilidad.java`, `src/RegistroNota.java` y `src/Main.java`) para reflejar fielmente nombres de clases, métodos, atributos, métricas reales y arreglos de prueba usados en el proyecto.

En cada algoritmo verifica:
- Cómo preserva el arreglo original (copia defensiva con `Arrays.copyOf`).
- Qué compara exactamente en su bucle interno y cómo contabiliza `comparaciones`.
- Qué movimiento realiza (`intercambios` vs. `desplazamientos`) y cuándo lo incrementa.
- Condiciones de parada o corte temprano (por ejemplo, `huboIntercambio` en Bubble Sort optimizado o `indiceMin != i` en Selection Sort).
- Comportamiento de estabilidad (qué ocurre ante elementos con clave igual).

### 2. Generación del organizador gráfico HTML autocontenido

Crea (o actualiza) el archivo `organizador_sorts.html` en la raíz del proyecto cumpliendo estos requisitos técnicos:

- **Autocontenido:** todo el HTML, CSS y diagramas visuales (SVG / HTML estructurado / JavaScript opcional sin dependencias externas) deben residir en el mismo archivo `organizador_sorts.html`, sin CDNs, fuentes remotas obligatorias ni recursos externos, de modo que funcione localmente al abrirlo en cualquier navegador.
- **Diseño claro y legible:** tipografía limpia del sistema, paleta de colores coherente, jerarquía visual clara, tarjetas bien espaciadas y diseño adaptable (responsive) apto para capturas de pantalla.

### 3. Secciones obligatorias de `organizador_sorts.html`

El documento debe incluir de forma clara y estructurada:

1. **Mapa conceptual de los tres algoritmos:**
   - Relaciones entre *Bubble Sort optimizado*, *Insertion Sort* y *Selection Sort* (familia de algoritmos elementales $O(n^2)$, estrategia principal de cada uno, tipo de operación dominante y casos de uso recomendados).
2. **Cuadro comparativo completo:**
   - Columnas para *Bubble Sort optimizado*, *Insertion Sort* y *Selection Sort*.
   - Filas obligatorias:
     - **Funcionamiento** (idea central del algoritmo).
     - **Mejor caso** (complejidad temporal y condición de entrada).
     - **Caso promedio** (complejidad temporal).
     - **Peor caso** (complejidad temporal y condición de entrada).
     - **Comparaciones** (fórmula y comportamiento en cada escenario).
     - **Intercambios o desplazamientos** (cantidad mínima, máxima y tipo de escritura en memoria).
     - **Estabilidad** (si preserva o no el orden relativo de claves iguales y por qué).
3. **Diagrama visual de las pasadas de Selection Sort:**
   - Trazado paso a paso sobre un arreglo concreto del proyecto (por ejemplo `{8, 3, 5, 1, 9, 2}`), diferenciando la zona ya ordenada, el elemento pivote `i`, la búsqueda del mínimo `indiceMin` y si se produce o no intercambio al final de cada pasada.
4. **Explicación de por qué Selection Sort realiza como máximo `n - 1` intercambios:**
   - Demostración intuitiva y matemática: el ciclo externo ejecuta `n - 1` pasadas (`i = 0` hasta `n - 2`) y en cada pasada efectúa a lo sumo **1 intercambio** (solo si `indiceMin != i`), lo que contrasta con los hasta $\frac{n(n-1)}{2}$ intercambios o desplazamientos de Bubble Sort e Insertion Sort.
5. **Explicación guiada del código fuente Java del proyecto:**
   - Análisis comentado de `BubbleSortOptimizado.java`, `InsertionSort.java`, `SelectionSort.java` y `OrdenadorObjetosSelection.java`, destacando el uso de `Arrays.copyOf`, `MetricasOrdenamiento`, `ProductoTienda.getPrecio()` y la invariante de cada bucle.
6. **Ejemplos visuales de ordenamiento:**
   - Comparación visual con los escenarios reales de `Main.java` (`Aleatorio: {8, 3, 5, 1, 9, 2}`, `Invertido: {6, 5, 4, 3, 2, 1}` y ordenamiento del catálogo `ProductoTienda[]` por precio ascendente), mostrando comparaciones, movimientos y estabilidad.

### 4. Verificación final

- Confirmar que todas las métricas, ejemplos y fragmentos de código citados en el HTML coincidan exactamente con las clases en `src/`.
- Verificar que `organizador_sorts.html` abra correctamente de manera local sin errores ni recursos faltantes.
