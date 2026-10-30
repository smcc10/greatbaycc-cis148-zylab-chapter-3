package lab3_18;

import java.util.Scanner;

public class LabProgram {
   public static void main(String[] args) {
      int seconds;
      int minutes;
      int hours;
      int totalSeconds;

      Scanner scnr = new Scanner(System.in);

      seconds = scnr.nextInt();
      minutes = scnr.nextInt();
      hours = scnr.nextInt();

      totalSeconds = seconds + (minutes * 60) + (hours * 3600);

      System.out.println(totalSeconds);
      
   }
}
