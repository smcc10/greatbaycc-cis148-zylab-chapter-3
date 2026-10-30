package lab3_16;

import java.util.Scanner;

public class LabProgram {
    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);

        String word = scnr.next();

        String postFix = word.substring(word.length() - 5);

        System.out.println("Postfix: " + postFix);
    }
}