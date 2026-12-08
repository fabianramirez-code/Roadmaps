# Ejercicios 037 - Cortocircuito (`&&`, `||`) frente a `&`, `|`

`&&` y `||` no evalúan el lado derecho si el izquierdo ya decide el resultado. `&` y `|` siempre evalúan ambos lados.

## 1
```java
int c = 0;
boolean r = c++ == 0 || c++ == 1;
System.out.println(r + " " + c);
```
<details><summary>Solución</summary>

`true 1`. El izquierdo es `true` (0 == 0), así que `||` no evalúa el derecho; `c` se incrementó una sola vez.
</details>

## 2
```java
int d = 0;
boolean r = d++ == 0 | d++ == 1;
System.out.println(r + " " + d);
```
<details><summary>Solución</summary>

`true 2`. `|` no hace cortocircuito: se evalúan ambos lados, `d` termina en 2.
</details>

## 3
```java
String s = null;
System.out.println(s != null && s.length() > 0);
System.out.println(s != null & s.length() > 0);
```
<details><summary>Solución</summary>

La primera imprime `false`. La segunda lanza `NullPointerException`: `&` evalúa `s.length()` aunque `s != null` ya sea `false`.
</details>

## 4
```java
int w = 5;
boolean r1 = (w > 3 || ++w > 10);
boolean r2 = (w < 3 && w++ > 0);
System.out.println(r1 + " " + r2 + " " + w);
```
<details><summary>Solución</summary>

`true false 5`. En ambos casos el lado izquierdo decide, por lo que `++w` y `w++` nunca se ejecutan.
</details>

## 5
```java
int a = 1, b = 2;
boolean r = a++ > 1 && b++ > 1 || a++ > 1;
System.out.println(r + " " + a + " " + b);
```
<details><summary>Solución</summary>

`true 3 2`. `&&` tiene más precedencia que `||`: `(a++ > 1 && b++ > 1) || (a++ > 1)`. `a++ > 1` → 1 > 1 es `false` (a=2), así que `b++` se salta. Luego `a++ > 1` → 2 > 1 es `true` (a=3).
</details>
