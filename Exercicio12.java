package exercicio;

import java.util.Scanner;

public class Exercicio12 {

	public static void main(String[] args) {

		Scanner tecl = new Scanner (System.in);
		
		int numero;
		
		System.out.println("Digite um numero");
		numero = tecl.nextInt();
		
		int fatorial = 1;
		
		for (int i = 1; i <= numero; i++) {
			fatorial *= i;
			
		}
		System.out.println("Fatorial é = " + fatorial );
		
		
	}

}
