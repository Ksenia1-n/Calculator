package ru.oivt.rectanglecli.util;

import java.util.Scanner;

public class InputUtils {
	
     public static double readPositiveDouble(Scanner sc, String prompt) {
	        double value;
	        while (true) {
	            System.out.print(prompt);
	            String input = sc.nextLine().trim();
	            
	            try {
	                value = Double.parseDouble(input);
	                if (value > 0) {
	                    return value;
	                } else {
	                    System.out.println("Ошибка: число должно быть положительным!");
	                }
	            } catch (NumberFormatException e) {
	                System.out.println("Ошибка: введите корректное число");
	            }

	        }
     }
}