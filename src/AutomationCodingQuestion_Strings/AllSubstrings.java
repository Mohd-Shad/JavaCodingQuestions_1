package AutomationCodingQuestion_Strings;

public class AllSubstrings {

    public static void main(String[] args){
        String str = "Java";
        subString(str);
    }

    public static void subString(String str){
        for(int i = 0; i < str.length(); i++ ){
            for(int j = i+1; j <= str.length(); j++){
                System.out.println(str.substring(i,j));
            }
        }

    }
/*
substring(int beginIndex, int endIndex)
Extracts characters within a specific range.
beginIndex: The starting position, which is inclusive.
endIndex: The ending position, which is exclusive (the character at this index is not included)
 */

}
