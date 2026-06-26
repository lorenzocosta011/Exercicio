package nivel1;

import java.util.Scanner;

public class Exercicio5 {

	public static void main(String[] args) {

		Scanner tecl = new Scanner (System.in);
	
		int numero;
		
		System.out.println("Verificar se Numero é Par ou Impar");
		System.out.println("");
		
		System.out.println("Digite um numero");
		numero = tecl.nextInt();
		
		if (numero % 2 == 0 ) {
			System.out.println("O numero é Par");
		} else {
			System.out.println("O numero é Impar");
		}
		
		
		tecl.close();
	}

}
