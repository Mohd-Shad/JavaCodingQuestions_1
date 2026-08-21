package AutomationCodingQuestion_Strings;

public class LongestSubstring {
   public static void main(String[] args){
      System.out.println(findLongestSubstring("abcabcbb"));

   }

   public static String findLongestSubstring(String s){
      String longest = "";
      for (int i = 0; i < s.length(); i++) {
         String current = "";
         for (int j = i; j < s.length(); j++) {
            char ch = s.charAt(j);
            if (current.indexOf(ch) != -1) {
               break;
            }
            current += ch;
            if (current.length() > longest.length()) {
               longest = current;
            }
         }
      }
      return longest;
   }
}

//indexOf() checks whether a character or text exists inside a String.
// it returns -1 if no value found if value found it return index of that value
