package nivel1;

import java.util.Scanner;

public class Exercico6 {
	
public static void main(String[] args) {
	
	Scanner tecl = new Scanner (System.in);
	
	int n1, n2;
	
	System.out.println("Digite um numero");
	n1 = tecl.nextInt();
	
	System.out.println("Digite outro Numero");
	n2 = tecl.nextInt();
	
	
		
	 if (n1 > n2) {
		System.out.println("o numero " + n1 + " é maior que " + n2);
	} else {
		System.out.println("o numero " + n2 +   " é maior que " + n1);
	} 
	
	tecl.close();
 }
}
