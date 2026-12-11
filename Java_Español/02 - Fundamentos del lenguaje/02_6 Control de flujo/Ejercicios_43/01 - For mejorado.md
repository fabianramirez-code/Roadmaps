# Ejercicios 043 - For mejorado (`for (tipo x : iterable)`)

Predice la salida **antes** de ejecutar. Reglas: la variable del bucle es una **copia** del elemento (en objetos, copia de la referencia); modificar una colección mientras se recorre con `for` mejorado lanza `ConcurrentModificationException`; recorrer `null` lanza `NullPointerException`.

## 1
```java
import java.util.Arrays;

public class Ej1 {
    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        for (int x : a) {
            x *= 2;
        }
        System.out.println(Arrays.toString(a));
    }
}
```
<details><summary>Solución</summary>

`[1, 2, 3]`. `x` es una copia del valor: reasignarla no toca el array. Para modificarlo hace falta el `for` clásico: `a[i] *= 2`.
</details>

## 2
```java
import java.util.Arrays;

public class Ej2 {
    public static void main(String[] args) {
        StringBuilder[] arr = {new StringBuilder("a"), new StringBuilder("b")};
        for (StringBuilder sb : arr) {
            sb.append("!");
            sb = new StringBuilder("z");
        }
        System.out.println(Arrays.toString(arr));
    }
}
```
<details><summary>Solución</summary>

`[a!, b!]`. `sb` copia la referencia: `append` modifica el objeto compartido (se ve en el array), pero `sb = new ...` solo cambia la copia local.
</details>

## 3
Pregunta clásica de entrevista: ¿qué ocurre en cada caso?
```java
import java.util.ArrayList;
import java.util.List;

public class Ej3 {
    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>(List.of(1, 2, 3, 4));
        for (Integer n : a) {
            if (n == 2) a.remove(n);
        }
        System.out.println(a);

        List<Integer> b = new ArrayList<>(List.of(1, 2, 3, 4));
        for (Integer n : b) {
            if (n == 3) b.remove(n);
        }
        System.out.println(b);
    }
}
```
<details><summary>Solución</summary>

El primer bucle lanza `ConcurrentModificationException`: tras quitar el 2, el iterador sigue (`hasNext()` es `true`) y `next()` detecta la modificación. El segundo (quitar el penúltimo elemento) **no** lanza nada y, si se ejecutara solo, imprimiría `[1, 2, 4]`: `hasNext()` da `false` porque el cursor ya igualó al nuevo tamaño. Es un comportamiento accidental, no hay que depender de él.

Forma correcta: `a.removeIf(n -> n == 2);` o un `Iterator` con `it.remove()`.
</details>

## 4
Escribe `contarLetras(String texto)` que devuelva cuántas veces aparece cada carácter, conservando el orden de primera aparición. Usa `for` mejorado. Prueba con `"banana"`.

<details><summary>Solución</summary>

```java
import java.util.LinkedHashMap;
import java.util.Map;

public class Ej4 {
    static Map<Character, Integer> contarLetras(String texto) {
        Map<Character, Integer> conteo = new LinkedHashMap<>();
        for (char c : texto.toCharArray()) {
            conteo.merge(c, 1, Integer::sum);
        }
        return conteo;
    }

    public static void main(String[] args) {
        System.out.println(contarLetras("banana")); // {b=1, a=3, n=2}
    }
}
```
`String` no es `Iterable`: se recorre con `toCharArray()`. `HashMap` no garantiza el orden; `LinkedHashMap` sí.
</details>

## 5
Escribe `maximo(int[][] m)` que devuelva el mayor valor de una matriz (puede tener filas de distinta longitud). Usa dos `for` mejorados anidados. Prueba con `{{3, 9}, {7}, {1, 4, 8}}`.

<details><summary>Solución</summary>

```java
public class Ej5 {
    static int maximo(int[][] m) {
        int max = Integer.MIN_VALUE;
        for (int[] fila : m) {
            for (int v : fila) {
                if (v > max) max = v;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(maximo(new int[][] {{3, 9}, {7}, {1, 4, 8}})); // 9
    }
}
```
Se inicia con `Integer.MIN_VALUE` y no con `0`, para que funcione con valores negativos.
</details>
