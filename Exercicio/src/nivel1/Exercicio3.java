package nivel1;

import java.util.Scanner;

public class Exercicio3 {

	public static void main(String[] args) {

		Scanner tecl = new Scanner (System.in);

		int n1, n2, total;
		
		System.out.println("Digite um numero");
		n1 = tecl.nextInt();
		
		System.out.println("Digite outro numero");
		n2 = tecl.nextInt();
		
		total = (n1 + n2);
		
		System.out.println("A soma dos numeros é " + total);
		
		tecl.close();
	}

}
