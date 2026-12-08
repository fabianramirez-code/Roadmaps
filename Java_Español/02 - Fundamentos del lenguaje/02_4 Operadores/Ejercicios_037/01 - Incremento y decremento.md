# Ejercicios 037 - Incremento y decremento (`++` / `--`)

Predice la salida **antes** de ejecutar. Regla: evalúa de izquierda a derecha; `x++` da el valor viejo y luego incrementa, `++x` incrementa y da el valor nuevo.

## 1
```java
int a = 5;
a = a++ + a++;
System.out.println(a);
```
<details><summary>Solución</summary>

`11`. Primer `a++` → 5 (a=6); segundo `a++` → 6 (a=7). Suma 5+6 = 11 y la asignación pisa el 7.
</details>

## 2
```java
int i = 3;
i = ++i + i++;
System.out.println(i);
```
<details><summary>Solución</summary>

`8`. `++i` → 4 (i=4); `i++` → 4 (i=5). Suma 4+4 = 8; la asignación pisa el 5.
</details>

## 3
```java
int x = 2;
x -= x-- - --x;
System.out.println(x);
```
<details><summary>Solución</summary>

`0`. En `x -= expr`, primero se guarda el valor izquierdo (2). Luego `x--` → 2 (x=1), `--x` → 0 (x=0); `2 - 0 = 2`. Resultado: `2 - 2 = 0`.
</details>

## 4
```java
int n = 1;
int r = n++ * 2 + n-- * 3;
System.out.println(r + " " + n);
```
<details><summary>Solución</summary>

`8 1`. `n++` → 1 (n=2): 1*2 = 2. `n--` → 2 (n=1): 2*3 = 6. Total 8, y `n` queda en 1 (aquí no hay asignación que lo pise).
</details>

## 5
```java
int z = 4;
z = z-- - --z;
System.out.println(z);
```
<details><summary>Solución</summary>

`2`. `z--` → 4 (z=3); `--z` → 2 (z=2). `4 - 2 = 2`.
</details>
