package lab3_22;

import java.util.Scanner;

public class LabProgram {
   public static void main(String[] args) {

      Scanner scnr = new Scanner(System.in);

	  double volume = 0.0;
      double area = 0.0;
      double r = 0.0;
      double h = 0.0;

      r = scnr.nextDouble();
      h = scnr.nextDouble();

      volume = (Math.PI * Math.pow(r, 2) * h);
      area = (2 * Math.PI * r * h) + (2 * Math.PI * Math.pow(r, 2));

      System.out.printf("Volume (cubic inches): %.2f\n", volume);
      System.out.printf("Surface area (square inches): %.2f\n", area);
	   
   }
}
