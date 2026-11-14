
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your desired Password: ");

        String password = input.nextLine();

        PasswordAnalyzer passwordAnalyzer = new PasswordAnalyzer(password);

        passwordAnalyzer.analyzePassword();

        input.close();
    }
}
