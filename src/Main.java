
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n");
            System.out.println("========================================");
            System.out.println("         SR PASSWORD ANALYZER");
            System.out.println("========================================");
            System.out.println("");
            System.out.println("  [1] Analyze Password");
            System.out.println("  [2] Password Strength Guide");
            System.out.println("  [3] Security Recommendations");
            System.out.println("  [4] About Application");
            System.out.println("  [0] Exit Application");
            System.out.println("");
            System.out.println("----------------------------------------");

            System.out.print("  Select an option: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n========================================");
                    System.out.println("        SR PASSWORD ANALYZER");
                    System.out.println("========================================");

                    System.out.print("Enter your password: ");
                    String password = scanner.nextLine();

                    if (password.length() >= 8) {

                        PasswordAnalyzer analyzer =
                                new PasswordAnalyzer(password);

                        analyzer.analyzePassword();

                    } else {

                        System.out.println("\n[WARNING] Password too short!");
                        System.out.println("Password must be at least 8 characters long.");

                    }
                break;

                case 2:

                    System.out.println("\n========================================");
                    System.out.println("         PASSWORD STRENGTH GUIDE");
                    System.out.println("========================================");
                    System.out.println("WEAK       : 0 - 40 points");
                    System.out.println("MEDIUM     : 60 - 80 points");
                    System.out.println("STRONG     : 100 points");
                    break;

                case 3:

                    System.out.println("\n========================================");
                    System.out.println("       SECURITY RECOMMENDATIONS");
                    System.out.println("========================================");
                    System.out.println("1. Use at least 12 characters");
                    System.out.println("2. Include uppercase letters");
                    System.out.println("3. Include lowercase letters");
                    System.out.println("4. Include numbers");
                    System.out.println("5. Include special characters");
                    System.out.println("6. Avoid personal information");
                    System.out.println("7. Never reuse passwords");
                    break;

                case 4:

                    System.out.println("\n========================================");
                    System.out.println("          ABOUT APPLICATION");
                    System.out.println("========================================");
                    System.out.println("Application: SR Password Analyzer");
                    System.out.println("Version    : 2.0");
                    System.out.println("Language   : Java");
                    System.out.println("Developer  : Shoaib Khan (2k26/CSM/120)\t Abdul Rafiu (2k26/CSM/120)");
                    break;

                case 0:

                    System.out.println("\n========================================");
                    System.out.println("       THANK YOU FOR USING SR PASSWORD ANALYZER");
                    System.out.println("========================================");
                    System.out.println("         Application Closed ");
                    break;

                default:

                    System.out.println("\n[ERROR] Invalid option!");
                    System.out.println("Please select a valid menu option.");

            }

            if (choice != 0) {

                System.out.println("\n");
                System.out.println("----------------------------------------");
                System.out.print("Press ENTER to return to Main Menu...");
                scanner.nextLine();

            }

        } while (choice != 0);

        scanner.close();

    }
}
