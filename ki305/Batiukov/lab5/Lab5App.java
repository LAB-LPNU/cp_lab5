package ki305.Batiukov.lab5;

import java.io.*;
import java.util.Scanner;

/**
 * Class Lab5App tests the functionality of Equations class
 * @author Batiukov
 * @version 1.0
 */
public class Lab5App {
    /**
     * Main method
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        Equations eq = new Equations();
        Scanner in = new Scanner(System.in);
        
        System.out.print("Enter X (degrees): ");
        try {
            double x = in.nextDouble();
            
            // 1. Обчислення
            eq.calculate(x);
            System.out.println("Result (calculated): " + eq.getResult());

            // 2. Робота з текстовим файлом
            eq.writeResTxt("textRes.txt");
            eq.readResTxt("textRes.txt");
            System.out.println("Result (from txt): " + eq.getResult());

            // 3. Робота з двійковим файлом
            eq.writeResBin("binRes.bin");
            eq.readResBin("binRes.bin");
            System.out.println("Result (from bin): " + eq.getResult());

        } catch (CalcException ex) {
            System.out.println(ex.getMessage());
        } catch (IOException ex) {
            System.out.println("IO Error: " + ex.getMessage());
        } catch (java.util.InputMismatchException ex) {
             System.out.println("Error: Invalid input (not a number).");
        } finally {
            in.close();
        }
    }
}
