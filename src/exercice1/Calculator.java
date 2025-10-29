package exercice1;

public class Calculator {

	public Calculator() {
	}

	// addition
	public double add(double a, double b) {
		return a + b;
	}

	// subtraction
	public double sud(double a, double b) {
		return a - b;
	}

	// la multiplication
	public double mul(double a, double b) {
		return a * b;
	}

	// la devision
	public double div(double a, double b) {
		if (b == 0) {
			throw new ArithmeticException("devision par 0 est impossible");
		}
		return a / b;
	}

}
