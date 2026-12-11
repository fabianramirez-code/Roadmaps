# Ejercicios 044 - Pattern matching en `switch` (Java 21+)

Reglas: se evalúan los `case` de arriba abajo; un patrón general antes de uno específico es un error de compilación (*dominancia*); `when` añade una guarda; un `switch` sobre un tipo `sealed` es exhaustivo sin `default`; `null` solo se acepta con `case null`.

## 1
Predice la salida de cada llamada.
```java
public class Ej1 {
    static String describir(Object o) {
        return switch (o) {
            case null -> "nulo";
            case Integer i when i > 0 -> "positivo " + i;
            case Integer i -> "entero " + i;
            case String s -> "texto de " + s.length();
            default -> "otro";
        };
    }

    public static void main(String[] args) {
        System.out.println(describir(5));
        System.out.println(describir(-3));
        System.out.println(describir("hola"));
        System.out.println(describir(null));
        System.out.println(describir(2.5));
    }
}
```
<details><summary>Solución</summary>

```
positivo 5
entero -3
texto de 4
nulo
otro
```
`0` también caería en `entero 0`, porque la guarda `i > 0` falla.
</details>

## 2
¿Compila? Si no, explica por qué y corrígelo.
```java
public class Ej2 {
    static String f(Object o) {
        return switch (o) {
            case Integer i -> "entero";
            case Integer i when i > 0 -> "positivo";
            default -> "otro";
        };
    }
}
```
<details><summary>Solución</summary>

No compila: `this case label is dominated by a preceding case label`. `case Integer i` ya cubre todos los enteros, así que el segundo es inalcanzable. Se corrige poniendo el caso con guarda **antes** del general.

```java
public class Ej2 {
    static String f(Object o) {
        return switch (o) {
            case Integer i when i > 0 -> "positivo";
            case Integer i -> "entero";
            default -> "otro";
        };
    }
}
```
</details>

## 3
Dada la jerarquía, escribe `area(Figura f)` con un `switch` **sin `default`**. Prueba con `Cuadrado(2)` y `Rectangulo(2, 3)`. Después piensa qué pasa si añades un `record Triangulo` a la jerarquía.
```java
public class Figuras {
    sealed interface Figura permits Circulo, Cuadrado, Rectangulo {}
    record Circulo(double radio) implements Figura {}
    record Cuadrado(double lado) implements Figura {}
    record Rectangulo(double ancho, double alto) implements Figura {}
}
```
<details><summary>Solución</summary>

```java
public class Figuras {
    sealed interface Figura permits Circulo, Cuadrado, Rectangulo {}
    record Circulo(double radio) implements Figura {}
    record Cuadrado(double lado) implements Figura {}
    record Rectangulo(double ancho, double alto) implements Figura {}

    static double area(Figura f) {
        return switch (f) {
            case Circulo c -> Math.PI * c.radio() * c.radio();
            case Cuadrado c -> c.lado() * c.lado();
            case Rectangulo r -> r.ancho() * r.alto();
        };
    }

    public static void main(String[] args) {
        System.out.println(area(new Cuadrado(2)));       // 4.0
        System.out.println(area(new Rectangulo(2, 3)));  // 6.0
    }
}
```
Al añadir `Triangulo`, el `switch` deja de compilar hasta que se cubra: esa es la ventaja frente a `default`, que ocultaría el caso olvidado. Cambios necesarios:

```java
sealed interface Figura permits Circulo, Cuadrado, Rectangulo, Triangulo {}
record Triangulo(double base, double altura) implements Figura {}

// dentro del switch de area():
case Triangulo t -> t.base() * t.altura() / 2;
```
</details>

## 4
Con *record patterns*, completa `clasificar(Punto p)` para devolver `"origen"`, `"eje X"` (y == 0), `"eje Y"` (x == 0) o `"plano"`. Predice el resultado para `(0,0)`, `(3,0)`, `(0,5)` y `(1,2)`.
```java
public class Ej4 {
    record Punto(int x, int y) {}
}
```
<details><summary>Solución</summary>

```java
public class Ej4 {
    record Punto(int x, int y) {}

    static String clasificar(Punto p) {
        return switch (p) {
            case Punto(int x, int y) when x == 0 && y == 0 -> "origen";
            case Punto(int x, int y) when y == 0 -> "eje X";
            case Punto(int x, int y) when x == 0 -> "eje Y";
            case Punto(int x, int y) -> "plano";
        };
    }

    public static void main(String[] args) {
        System.out.println(clasificar(new Punto(0, 0))); // origen
        System.out.println(clasificar(new Punto(3, 0))); // eje X
        System.out.println(clasificar(new Punto(0, 5))); // eje Y
        System.out.println(clasificar(new Punto(1, 2))); // plano
    }
}
```
El caso más específico (`origen`) va primero. El último patrón sin guarda cubre todo `Punto`, por eso no hace falta `default`.
</details>

## 5
¿Qué imprime cada bloque?
```java
public class Ej5 {
    public static void main(String[] args) {
        String s = null;
        try {
            String r = switch (s) {
                case "a" -> "es a";
                default -> "otro";
            };
            System.out.println(r);
        } catch (NullPointerException e) {
            System.out.println("NPE");
        }

        Object o = null;
        String r2 = switch (o) {
            case String t -> "texto";
            case null, default -> "nulo u otro";
        };
        System.out.println(r2);
    }
}
```
<details><summary>Solución</summary>

```
NPE
nulo u otro
```
Un `switch` sin `case null` lanza `NullPointerException` ante `null` (también con `default`). `case null, default` lo trata explícitamente.
</details>
