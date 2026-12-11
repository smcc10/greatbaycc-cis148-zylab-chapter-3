package lab3_20;

import java.util.Scanner;

public class LabProgram {
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);

      double nicklesValue = 0.05;
      double dimesValue = 0.10;
      double quartersValue = 0.25;
      double dimesInput = 0.0;
      double quartersInput = 0.0;
      double nicklesInput = 0.0;
      double dollars = 0.0;


      nicklesInput = scnr.nextInt();
      dimesInput = scnr.nextInt();
      quartersInput = scnr.nextInt();

      nicklesValue = (nicklesInput * nicklesValue);
      dimesValue = (dimesInput * dimesValue);
      quartersValue = (quartersInput * quartersValue);
      dollars = (nicklesValue + dimesValue + quartersValue);

      System.out.printf("Amount: $%.2f\n", dollars);
   }
}
