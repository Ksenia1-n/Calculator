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
     
     public static int readInt(Scanner sc, String prompt, int min, int max) {
    	    int value;
    	    while (true) {
    	        System.out.print(prompt);
    	        String input = sc.nextLine().trim();
    	        
    	        try {
    	            value = Integer.parseInt(input);
    	            if (value >= min && value <= max) {
    	                return value;
    	            } else {
    	                System.out.printf("❌ Ошибка: введите число от %d до %d%n", min, max);
    	            }
    	        } catch (NumberFormatException e) {
    	            System.out.println("❌ Ошибка: введите целое число!");
    	        }
    	    }
    	}
     
     public static void pause(Scanner sc) {
    	    System.out.print("\n⏎ Нажмите Enter для продолжения...");
    	    sc.nextLine();
    	}
    	}
    	     