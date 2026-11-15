
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       PASSWORD ANALYZER");
        System.out.println("================================");

        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        PasswordAnalyzer analyzer = new PasswordAnalyzer(password);

        analyzer.analyzePassword();

        scanner.close();
    }
}
