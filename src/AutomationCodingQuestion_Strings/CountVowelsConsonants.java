package AutomationCodingQuestion_Strings;

public class CountVowelsConsonants {
    public static void main(String[] args){
        String str = "Automation";
        int vowels = 0, consonants = 0;
        for(char ch : str.toLowerCase().toCharArray()){
            if(ch >= 'a' && ch <= 'z'){
                if("aeiou".indexOf(ch) != -1){
                    vowels++;
                }
                else{
                    consonants++;
                }
            }
        }
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }
}
