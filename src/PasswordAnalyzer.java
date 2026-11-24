
public class PasswordAnalyzer {

    private String password;
    private int score;
    private SecurityRules rules;

    public PasswordAnalyzer(String password) {
        this.password = password;
        this.rules = new SecurityRules();
    }

    public void analyzePassword() {

        score = 0;
        String suggestions = "";

        if (checkLength()) {
            score += 20;
        } else {
            suggestions += "- Increase password length\n";
        }

        if (checkUppercase()) {
            score += 20;
        } else {
            suggestions += "- Add uppercase letters\n";
        }

        if (checkLowercase()) {
            score += 20;
        } else {
            suggestions += "- Add lowercase letters\n";
        }

        if (checkDigits()) {
            score += 20;
        } else {
            suggestions += "- Add numbers\n";
        }

        if (checkSpecialCharacters()) {
            score += 20;
        } else {
            suggestions += "- Add special characters\n";
        }

        String strength;

        if (score > 80) {
            strength = "Strong";
        }
        else if (score >= 60) {
            strength = "Medium";
        }
        else {
            strength = "Weak";
        }

        if (suggestions.isEmpty()) {
            suggestions = "Excellent! All basic security rules passed";
        }

        PasswordResult result =
                new PasswordResult(score, strength, suggestions);

        result.displayResult();
    }

    private boolean checkLength() {
        return rules.checkLength(password) >= rules.getMinimumLength();
    }

    private boolean checkUppercase() {

        int i = 0;

        while (i < password.length()) {

            if (Character.isUpperCase(password.charAt(i))) {
                return true;
            }

            i++;
        }

        return false;
    }

    private boolean checkLowercase() {

        int i = 0;

        while (i < password.length()) {

            if (Character.isLowerCase(password.charAt(i))) {
                return true;
            }

            i++;
        }

        return false;
    }

    private boolean checkDigits() {

        int i = 0;

        while (i < password.length()) {

            if (Character.isDigit(password.charAt(i))) {
                return true;
            }

            i++;
        }

        return false;
    }

    private boolean checkSpecialCharacters() {

        int i = 0;

        while (i < password.length()) {

            if (!Character.isLetterOrDigit(password.charAt(i))) {
                return true;
            }

            i++;
        }

        return false;
    }
}
