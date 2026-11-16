
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("");
        System.out.println("================================");
        System.out.println("\tPASSWORD ANALYZER");
        System.out.println("================================");
        System.out.println("");
        System.out.print("Enter your password:  ");
        String password = scanner.nextLine();
        System.out.println("");
            
        int length = password.length();

        if (length >= 8) {

            PasswordAnalyzer analyzer = new PasswordAnalyzer(password);

            analyzer.analyzePassword();

        } else {

            System.out.println("Note: Password must be at least 8 characters long.");

        }

        scanner.close();
    }
}
