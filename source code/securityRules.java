public class securityRules{
    private static final int Min_Length = 8;
    private static final int Recommended_Length = 10;
    public int length;

    public int getMinimumLength(){
        return Min_Length;
    }

    public int getRecommendedLength(){
        return Recommended_Length;
    }

    public int checkLength(String Password){
        int length = Password.length();

        return length;
    }
}