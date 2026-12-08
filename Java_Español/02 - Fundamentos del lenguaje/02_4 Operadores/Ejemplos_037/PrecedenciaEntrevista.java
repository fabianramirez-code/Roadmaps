// Explicación paso a paso de cada caso: nota 037 (sección "Casos de entrevista").
public class PrecedenciaEntrevista {
    public static void main(String[] args) {

        // ++ y --
        int i = 5;
        i = i++ + ++i;
        System.out.println(i);                 // 12
        int a = 1;
        a = a++;
        System.out.println(a);                 // 1
        int x = 3;
        x += x++ * 2;
        System.out.println(x);                 // 9
        int y = 10;
        y = y++ + y--;
        System.out.println(y);                 // 21

        // Asignaciones compuestas encadenadas
        int p = 1, q = 2;
        p += q -= 1;
        System.out.println(p + " " + q);        // 2 1

        // Índice de array
        int[] arr = {0, 0, 0};
        int k = 0;
        arr[k] = k = 2;
        System.out.println(java.util.Arrays.toString(arr)); // [2, 0, 0]

        // Bits
        System.out.println(5 & 3 | 4 ^ 1);     // 5
        System.out.println(1 << 2 + 3);        // 32
        System.out.println(~5 + 1);            // -5
        System.out.println(-~5);               // 6
        System.out.println(1 << 33);           // 2
        System.out.println(-1 >>> 28);         // 15

        // Lógicos
        System.out.println(true || false && false);    // true
        System.out.println((true || false) && false);  // false
        System.out.println(!true == false);            // true

        // Relacionales frente a igualdad
        int m = 1, n = 2, o = 3, r = 4;
        System.out.println(m < n == o < r);    // true
        // System.out.println(1 < 2 < 3);      // no compila

        // Ternario
        int v = 4;
        String s = v > 5 ? "alto" : v > 2 ? "medio" : "bajo";
        System.out.println(s);                 // medio
        // String t = "x" + true ? "a" : "b";  // no compila
        System.out.println(true ? 1 : 2.0);    // 1.0

        // Cast y unarios
        System.out.println((int) 3.9 + 0.5);   // 3.5
        System.out.println((int) (3.9 + 0.5)); // 4
        System.out.println(-7 % 3);            // -1
        System.out.println(-7 / 2);            // -3

        // Concatenación y char
        System.out.println('a' + 'b' + "c");   // 195c
        System.out.println("" + 'a' + 1);      // a1
        System.out.println('a' + 1);           // 98
        System.out.println((char) ('a' + 1));  // b
        System.out.println(5 + 3 + "" + 5 + 3);// 853

        // instanceof
        Object obj = "hola";
        System.out.println(obj instanceof String == true); // true

        // Cortocircuito con efectos secundarios
        int c = 0;
        boolean b1 = c++ > 0 && c++ > 0;
        System.out.println(b1 + " " + c);      // false 1
        int d = 0;
        boolean b2 = d++ > 0 & d++ > 0;
        System.out.println(b2 + " " + d);      // false 2

        // Compuestos con cast implícito
        byte bt = 10;
        bt += 5;
        // bt = bt + 5;                        // no compila
        System.out.println(bt);                // 15
    }
}
