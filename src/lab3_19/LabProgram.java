package lab3_19;

import java.util.Scanner;

public class LabProgram {
   public static void main(String[] args) {
      int seconds;
      int minutes;
      int hours;
      int totalSeconds;
      int totalMinutes;
      int totalHours;

      Scanner scnr = new Scanner(System.in);

      seconds = scnr.nextInt();

      totalSeconds = seconds % 60;
      totalMinutes = (seconds / 60) % 60;
      totalHours = seconds / 3600;

      System.out.println(totalSeconds + " seconds");
      System.out.println(totalMinutes + " minutes");
      System.out.println(totalHours + " hours");
      

   }
}
