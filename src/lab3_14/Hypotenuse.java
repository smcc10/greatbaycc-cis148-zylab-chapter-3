package lab3_14;

import java.util.Scanner;

public class Hypotenuse {
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);

      double side1;
      double side2;
      double side3;

      side1 = scnr.nextDouble();
      side2 = scnr.nextDouble();

      side3 = Math.sqrt(Math.pow(side1, 2) + Math.pow(side2, 2));

      System.out.printf("Hypotenuse: %.2f\n", side3);
   }
}
