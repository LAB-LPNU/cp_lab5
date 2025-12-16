package ki305.Batiukov.lab5;
import java.io.*;
import java.util.Scanner;

/**
 * Class Equations implements method for y=ctg(x) expression calculation and file I/O
 * @author Batiukov
 * @version 1.0
 */
public class Equations {
    private double result;

    /**
     * Method calculates the cotangent of an angle
     * @param x Angle in degrees
     * @throws CalcException if the result is undefined (division by zero)
     */
    public void calculate(double x) throws CalcException {
        double rad = Math.toRadians(x);
        
        // Перевірка на ділення на нуль (для ctg це точки 0, 180, 360...)
        if (Math.abs(Math.sin(rad)) < 1e-10) {
            throw new CalcException("Exception: Cotangent is undefined for " + x + " degrees.");
        }
        
        result = 1.0 / Math.tan(rad);
        
        // Додатковий захист
        if (Double.isNaN(result) || Double.isInfinite(result)) {
             throw new CalcException("Exception: Result is not a number or Infinite.");
        }
    }

    /**
     * Returns the calculated result
     * @return Current result
     */
    public double getResult() {
        return result;
    }

    /**
     * Writes result to a text file
     * @param fName File name
     * @throws FileNotFoundException
     */
    public void writeResTxt(String fName) throws FileNotFoundException {
        PrintWriter f = new PrintWriter(fName);
        f.printf("%f", result);
        f.close();
    }

    /**
     * Reads result from a text file
     * @param fName File name
     */
    public void readResTxt(String fName) {
        try {
            File f = new File(fName);
            if (f.exists()) {
                Scanner s = new Scanner(f);
                // Встановлюємо локаль, щоб коректно читати крапку як роздільник
                s.useLocale(java.util.Locale.US);
                result = s.nextDouble();
                s.close();
            } else {
                throw new FileNotFoundException("File " + fName + " not found.");
            }
        } catch (FileNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Writes result to a binary file
     * @param fName File name
     * @throws IOException
     */
    public void writeResBin(String fName) throws IOException {
        DataOutputStream f = new DataOutputStream(new FileOutputStream(fName));
        f.writeDouble(result);
        f.close();
    }

    /**
     * Reads result from a binary file
     * @param fName File name
     * @throws IOException
     */
    public void readResBin(String fName) throws IOException {
        DataInputStream f = new DataInputStream(new FileInputStream(fName));
        result = f.readDouble();
        f.close();
    }
}
