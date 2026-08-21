package AutomationCodingQuestion_Strings;

public class UniqueDuplicateCharacters {
    public static void main(String[] args){
        String str = "MohdShadUsmani";
        //findUnique(str);
        findDuplicate(str);

    }

    public static void findUnique(String name){
        for(int i = 0; i < name.length(); i++){
            int count = 0;
            for(int j = 0; j < name.length(); j++){
                if(name.charAt(i) == name.charAt(j)){
                    count++;
                }
            }
            if (count == 1) {
                System.out.print(name.charAt(i) + " ");
            }
        }
    }

    public static void findDuplicate(String name){
        for(int i = 0; i < name.length(); i++){
            int count = 0;
            for(int j = 0; j < name.length(); j++){
                if(name.charAt(i) == name.charAt(j)){
                    count++;
                }
            }
            if (count > 1) {
                // Print only first occurrence
                boolean alreadyPrinted = false;

                for (int k = 0; k < i; k++) {
                    if (name.charAt(k) == name.charAt(i)) {
                        alreadyPrinted = true;
                        break;
                    }
                }
                if (!alreadyPrinted) {
                    System.out.print(name.charAt(i) + " ");
                }
            }
        }
    }
}
