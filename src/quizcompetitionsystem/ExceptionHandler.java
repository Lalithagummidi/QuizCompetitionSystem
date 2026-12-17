package quizcompetitionsystem;

import java.util.Scanner;

 public class ExceptionHandler {
	public static int readInt(Scanner scanner, String message) throws NumberFormatException{

        System.out.println(message);
           int number = Integer.parseInt(scanner.nextLine()); 
           return number;
	}
	public static void validateChoice(int choice, int maxChoice) throws IllegalArgumentException{
		if(choice < 1 || choice >maxChoice) {
			throw new IllegalArgumentException("Invalid Menu Choice! Please select a valid option. ");
		}
	}
}
