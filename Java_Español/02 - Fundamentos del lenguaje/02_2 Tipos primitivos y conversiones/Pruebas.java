public class Pruebas {
	public static void main (String[] args){
	
		char x = 'a';
		int n = x + 1;            // 98: la suma promociona a int
		char y = (char) (x + 1);  // 'b': hace falta casting
		x++;                      // válido: 'b' (el incremento incluye cast implícito)

		System.out.println(y);


	}
}
