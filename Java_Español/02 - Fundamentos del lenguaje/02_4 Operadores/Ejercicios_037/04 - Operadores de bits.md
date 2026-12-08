# Ejercicios 037 - Operadores de bits y desplazamientos

Referencia: `12 = 1100`, `10 = 1010`.

## 1
```java
System.out.println(12 & 10);
```
<details><summary>Solución</summary>

`8` (`1100 & 1010 = 1000`).
</details>

## 2
```java
System.out.println(12 ^ 10 | 1);
```
<details><summary>Solución</summary>

`7`. `^` antes que `|`: `12 ^ 10 = 0110 = 6`; `6 | 1 = 7`.
</details>

## 3
```java
System.out.println(-16 >> 2);
```
<details><summary>Solución</summary>

`-4`. `>>` conserva el signo (rellena con 1s): -16 / 4.
</details>

## 4
```java
System.out.println(-16 >>> 28);
```
<details><summary>Solución</summary>

`15`. `>>>` rellena con ceros; solo quedan los 4 bits altos de `-16` (`1111`) → 15.
</details>

## 5
```java
System.out.println(1 << 31);
```
<details><summary>Solución</summary>

`-2147483648`. El bit 1 llega al bit de signo del `int` (`Integer.MIN_VALUE`).
</details>
