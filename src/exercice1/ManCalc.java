package exercice1;

import java.util.Scanner;

public class ManCalc {

	public static void main(String[] args) {
		Calculator calculator = new Calculator();
		try {
			System.out.println("10/2 = "+calculator.div(10, 2));
			System.out.println("10/0 = "+calculator.div(10, 0));
		} catch (ArithmeticException e) {
			System.out.println("Erreur de calcule : "+e.getMessage());
		} finally {
			System.out.println("fin de calcule");
		}
	}
}
