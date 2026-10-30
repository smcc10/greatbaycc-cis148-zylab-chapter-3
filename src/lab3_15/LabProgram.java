package lab3_15;

import java.util.Scanner;

public class LabProgram {
	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);

		String word = scnr.next();
		System.out.println("Prefix: " + word.substring(0, 5));
	}
}
