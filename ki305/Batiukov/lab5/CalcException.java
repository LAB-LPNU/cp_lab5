package ki305.Batiukov.lab5;

/**
 * Class CalcException implements exception for calculation method of y=ctg(x) expression
 * @author Batiukov
 * @version 1.0
 */
public class CalcException extends ArithmeticException {
    /**
     * Constructor
     */
    public CalcException() {
    }

    /**
     * Constructor with message
     * @param cause The error message
     */
    public CalcException(String cause) {
        super(cause);
    }
}
