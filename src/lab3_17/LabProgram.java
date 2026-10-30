package lab3_17;

import java.util.Scanner;

public class LabProgram {
   
	public static void main(String[] args) {

		Scanner scnr = new Scanner(System.in);

		String word = scnr.next();

		int mid = word.length()/2;

		System.out.println("Midfix: " + word.substring(mid, mid + 1));

	}
}
