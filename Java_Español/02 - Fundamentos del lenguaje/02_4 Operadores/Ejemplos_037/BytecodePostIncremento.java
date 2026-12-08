public class BytecodePostIncremento {
    public static void main(String[] args) {
        int a = 1;
        a = a++;       // POST: la asignacion pisa el incremento
        int b = 1;
        b = ++b;       // PRE: el incremento se conserva
        System.out.println(a + " " + b);   // 1 2
    }
}
