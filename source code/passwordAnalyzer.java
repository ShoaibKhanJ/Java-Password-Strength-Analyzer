class PasswordAnalyzer
{
    private String password;
    private int score;
    private SecurityRules rules;

    public PasswordAnalyzer(String password)
    {
        this.password = password;
        this.rules = new SecurityRules();
    }

    public void analyzePassword()
    {
        score = 0;

        if (checkLength()) 
        {
            score += 20;    
        }

        if (checkUppercase()) 
        {
            score += 20;    
        }

        if (checkLowercase()) 
        {
            score += 20;    
        }

        if (checkDigits()) 
        {
            score += 20;    
        }

        if (checkSpecialCharacters()) 
        {
            score += 20;    
        }

        if (score > 80)
        {
            System.out.println("Password Strength: Strong");    
        }

        else if (score >= 60)
        {
            System.out.println("Password Strength: Medium");    
        }

        else
        {
            System.out.println("Password Strength: Weak");
        }
    }

    private boolean checkLength()
    {
        return rules.checkLength(password) >= rules.getMinimumLength();
    }


    private boolean checkUppercase()
    {
        int i = 0;

        while (i < password.length())
        {
            if (Character.isUpperCase(password.charAt(i)))
            {
                return true;
            }

        i++;
        }

        return false;
    }


    private boolean checkLowercase()
    {
        int i = 0;

        while (i < password.length())
        {
            if (Character.isLowerCase(password.charAt(i)))
            {
                return true;
            }
        i++;
        }
            return false;
    }

    private boolean checkDigits()
    {
        int i = 0;

        while (i < password.length())
        {
            if (Character.isDigit(password.charAt(i)))
            {
                return true;
            }
        i++;
        }
            return false;
    }


    private boolean checkSpecialCharacters()
    {
        int i = 0;

        while (i < password.length())
        {
            if (!Character.isLetterOrDigit(password.charAt(i)))
            {
                return true;
            }
        i++;
        }
            return false;
    }
}