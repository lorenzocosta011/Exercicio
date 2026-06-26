package nivel1;

import java.util.Scanner;

import java.time.LocalTime;

public class Exercicio2 {

	public static void main(String[] args) {
		
		Scanner tecl = new Scanner (System.in);
		
		String guarda;
		
		boolean hora;
		
		System.out.println("Qual é seu nome ?");
		guarda =  tecl.nextLine();
		
		
			System.out.println("Boa tarde " + guarda);
		
		
		
		
		tecl.close();
	}

}
