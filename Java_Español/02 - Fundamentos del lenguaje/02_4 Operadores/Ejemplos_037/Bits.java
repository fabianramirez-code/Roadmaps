public class Bits {
	public static void main (String[] args){
	
		int n = 8;

		System.out.println(n >> 1);    // -4          (conserva el signo)
        System.out.println(n >>> 1);   // 2147483644  (rellena con ceros)
        System.out.println(1 << 3);    // 8
        System.out.println(1 << 33);   // 2
        System.out.println(6 & 3);     // 2  (110 & 011 = 010)
        System.out.println(6 | 3);     // 7  (111)
        System.out.println(6 ^ 3);     // 5  (101)
        System.out.println(~6);        // -7

	}	
}
