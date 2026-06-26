package nivel1;

import java.util.Scanner;

public class Exercicio7 {

	public static void main(String[] args) {

		Scanner tecl = new Scanner (System.in);
		
		int n1, n2, n3;
		
		System.out.println("Digite um numero");
		n1 = tecl.nextInt();
		
		System.out.println("Digite outro numero");
		n2 = tecl.nextInt();
		
		System.out.println("Digite outro numero");
		n3 = tecl.nextInt();
		
		int nuemero ;
		
		if (n1 > n2 && n1 > n3) {
			System.out.println("o numero "  + n1 + " é maior que o numero " + n2 + " e " + n3);
		} 
		
		if (n2 > n1 && n2 > n3) {
			System.out.println("o numero "  + n2 + " é maior que o numero " + n1 + " e " + n3);
		} else {
			System.out.println("o numero "  + n3 + " é maior que o numero " + n2 + " e " + n1);
		}
		
		tecl.close();
	}

}
