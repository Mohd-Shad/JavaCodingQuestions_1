package AutomationCodingQuestion_Strings;

import java.util.HashSet;

public class RemoveDuplicateCharacter {
    public static void main(String[] args){
        String str = "Programming";
        HashSet<Character> set = new HashSet<>();
        String result = "";

        for(char ch : str.toCharArray()){
            if(!set.contains(ch)){
                set.add(ch);
                result += ch;
            }
        }
        System.out.println(result);
    }
}
