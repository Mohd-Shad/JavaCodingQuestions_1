package AutomationCodingQuestion_Strings;

public class ReverseWordsInString {
    public static void main(String[] args){
        String str = "Java is prgramming language";
        String[] words = str.split(" ");
        for(int i = words.length-1; i >= 0; i--){
            System.out.println(words[i] + " ");
        }
    }
}


