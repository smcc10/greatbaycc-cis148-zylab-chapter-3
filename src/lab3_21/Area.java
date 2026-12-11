package lab3_21;

import java.util.Scanner;

public class Area {

	public static void main(String[] args) {

		Scanner scnr = new Scanner(System.in);
	    double a = 0.0;
	    double b = 0.0;
	    double c = 0.0;
		double s = 0.0;
		double yourValue = 0.0;

		a = scnr.nextDouble();
		b = scnr.nextDouble();
		c = scnr.nextDouble();

		s = (a + b + c) / 2;

		yourValue = Math.sqrt(s*(s-a)*(s-b)*(s-c));

		System.out.printf("Triangle area = %.2f\n", yourValue);

	}
}
