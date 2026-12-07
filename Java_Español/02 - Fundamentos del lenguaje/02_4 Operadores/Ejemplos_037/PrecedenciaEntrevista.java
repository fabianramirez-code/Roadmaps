public class PrecedenciaEntrevista {
    public static void main(String[] args) {

        // --- Incremento y decremento ---
        int i = 5;
        i = i++ + ++i;                 // 5 (i=6) + 7 (i=7) = 12 -> i = 12
        System.out.println(i);         // 12
        int a = 1;
        a = a++;                       // a++ devuelve 1, luego la asignación pisa el incremento
        System.out.println(a);         // 1
        int x = 3;
        x += x++ * 2;                  // x = 3 + (3 * 2) = 9 (el x de la izquierda se guarda ANTES)
        System.out.println(x);         // 9
        int y = 10;
        y = y++ + y--;                 // 10 + 11 = 21
        System.out.println(y);         // 21

        // --- Asignaciones compuestas encadenadas (derecha a izquierda) ---
        int p = 1, q = 2;
        p += q -= 1;                   // q = 1; luego p = 1 + 1 = 2
        System.out.println(p + " " + q); // 2 1

        // --- Índice de array: se evalúa antes que la asignación ---
        int[] arr = {0, 0, 0};
        int k = 0;
        arr[k] = k = 2;                // arr[0] = 2 (el índice se fija antes); arr[2] sigue en 0
        System.out.println(java.util.Arrays.toString(arr)); // [2, 0, 0]

        // --- Operadores de bits ---
        System.out.println(5 & 3 | 4 ^ 1);   // 5   (& > ^ > |)  ->  (5&3) | (4^1) = 1 | 5
        System.out.println(1 << 2 + 3);      // 32  (+ antes que <<)
        System.out.println(~5 + 1);          // -5  (~ antes que +)
        System.out.println(-~5);             // 6
        System.out.println(1 << 33);         // 2   (se usan solo los 5 bits bajos: 33 % 32 = 1)
        System.out.println(-1 >>> 28);       // 15  (>>> rellena con ceros)

        // --- Lógicos ---
        System.out.println(true || false && false);    // true  (&& antes que ||)
        System.out.println((true || false) && false);  // false
        System.out.println(!true == false);            // true  ((!true) == false)

        // --- Relacionales vs igualdad ---
        int m = 1, n = 2, o = 3, r = 4;
        System.out.println(m < n == o < r);  // true: (m<n) == (o<r)
        // System.out.println(1 < 2 < 3);    // error: boolean < int no existe

        // --- Ternario (derecha a izquierda) ---
        int v = 4;
        String s = v > 5 ? "alto" : v > 2 ? "medio" : "bajo";
        System.out.println(s);               // medio
        // String t = "x" + true ? "a" : "b"; // error: + antes que ?:, la condición sería un String
        System.out.println(true ? 1 : 2.0);  // 1.0 (promoción numérica binaria en el ternario)

        // --- Cast y unarios ---
        System.out.println((int) 3.9 + 0.5);    // 3.5  (el cast afecta solo a 3.9)
        System.out.println((int) (3.9 + 0.5));  // 4
        System.out.println(-7 % 3);             // -1 (el signo sigue al dividendo)
        System.out.println(-7 / 2);             // -3 (trunca hacia cero)

        // --- Concatenación y char ---
        System.out.println('a' + 'b' + "c");    // 195c  (char + char es int)
        System.out.println("" + 'a' + 1);       // a1
        System.out.println('a' + 1);            // 98
        System.out.println((char) ('a' + 1));   // b
        System.out.println(5 + 3 + "" + 5 + 3); // 853

        // --- instanceof ---
        Object obj = "hola";
        System.out.println(obj instanceof String == true); // true

        // --- Cortocircuito con efectos secundarios ---
        int c = 0;
        boolean b1 = c++ > 0 && c++ > 0;        // false, el segundo c++ NO se ejecuta
        System.out.println(b1 + " " + c);       // false 1
        int d = 0;
        boolean b2 = d++ > 0 & d++ > 0;         // false, con & se ejecutan los dos
        System.out.println(b2 + " " + d);       // false 2

        // --- Compuestos con cast implícito ---
        byte bt = 10;
        bt += 5;                                // compila: bt = (byte)(bt + 5)
        // bt = bt + 5;                         // error: bt + 5 es int
        System.out.println(bt);                 // 15
    }
}
