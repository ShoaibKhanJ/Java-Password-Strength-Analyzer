public class PasswordResult{
    private int score;
    private String strength;
    private String suggestions;


    public PasswordResult(int score, String strength, String suggestions){
        this.score = score;
        this.strength = strength;
        this.suggestions = suggestions;
    }

    public int getScore(){
        return score;
    }

    public String getStrength(){
        return strength;
    }

    public String getSuggestion(){
        return suggestions;
    }

    public void  displayResult(){
        System.out.println("================================");
        System.out.println("   PASSWORD STRENGTH ANALYZER   ");
        System.out.println("================================");
        System.out.println("");
        System.out.println("Password Score : " + this.score + " / 100");
        System.out.println("Strength : "+ this.strength);
        System.out.println("Suggestions");
        System.out.println(this.suggestions);
        System.out.println("");
        System.out.println("================================");
        System.out.println("");
    }

}