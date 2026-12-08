# Ejercicios 037 - Precedencia y asociatividad

Recuerda: `* / %` antes que `+ -`; `<< >>` después de `+ -`; `&` > `^` > `|`; las asignaciones asocian de derecha a izquierda.

## 1
```java
System.out.println(2 + 3 * 4 % 5);
```
<details><summary>Solución</summary>

`4`. `3 * 4 = 12`, `12 % 5 = 2` (mismo nivel, izquierda a derecha), `2 + 2 = 4`.
</details>

## 2
```java
int a = 2, b = 3;
a *= b += 1;
System.out.println(a + " " + b);
```
<details><summary>Solución</summary>

`8 4`. Asocia de derecha a izquierda: `b += 1` → b=4; luego `a *= 4` → 8.
</details>

## 3
```java
System.out.println(8 >> 1 + 1);
```
<details><summary>Solución</summary>

`2`. `+` tiene más precedencia que `>>`: `8 >> 2 = 2`.
</details>

## 4
```java
System.out.println(1 + 2 + "3" + 4 * 2);
```
<details><summary>Solución</summary>

`338`. `1 + 2 = 3` (numérico), `3 + "3"` → `"33"`, `4 * 2 = 8` se resuelve antes, y `"33" + 8` → `"338"`.
</details>

## 5
```java
System.out.println(2 ^ 3 & 1 | 4);
```
<details><summary>Solución</summary>

`7`. Orden: `&`, luego `^`, luego `|`. `3 & 1 = 1`; `2 ^ 1 = 3`; `3 | 4 = 7`.
</details>
