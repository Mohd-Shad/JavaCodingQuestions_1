package AutomationCodingQuestion_Strings;

public class ReverseEachWordInString {
    public static void main(String[] args){
        String str = "Java is programming language";
        String[] words =  str.split(" ");
        StringBuilder result = new StringBuilder();
        for(String word : words){
            StringBuilder rev = new StringBuilder();
            for(int i = word.length()-1; i >= 0; i--){
                rev.append(word.charAt(i));
            }
            result.append(rev).append(" ");
        }
        System.out.println(result);
    }
}
