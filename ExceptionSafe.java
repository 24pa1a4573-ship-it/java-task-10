import java.io.*;
import java.util.logging.*;

public class Main {

    static Logger log = Logger.getLogger(Main.class.getName());

    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18)
            throw new InvalidAgeException("Age must be 18+");
        System.out.println("Valid age");
    }

    public static void main(String[] args) {

        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            log.severe("Arithmetic error");
        }

        try {
            String s = null;
            s.length();
        } catch (NullPointerException e) {
            log.warning("Null value error");
        }

        try {
            checkAge(16);
        } catch (InvalidAgeException e) {
            log.info(e.getMessage());
        } finally {
            System.out.println("Execution completed");
        }
    }
}