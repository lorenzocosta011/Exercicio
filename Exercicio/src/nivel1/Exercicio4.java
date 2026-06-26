package nivel1;

import java.util.Scanner;

public class Exercicio4 {

	public static void main(String[] args) {

		Scanner tecl = new Scanner (System.in);
		
		int celsius, total;
		
		System.out.println("Converter Celsius para Fahrenheit");
		System.out.println("");
		
		System.out.println("Digite o valor de Celsius:");
		celsius = tecl.nextInt();
		
		total = (int) (celsius * 1.8 + 32);
		
		System.out.println("O valor convertido é " + total);
		
		tecl.close();
		
	}

}
