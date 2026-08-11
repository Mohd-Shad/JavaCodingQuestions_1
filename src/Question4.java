public class Question4 {
    public static void main(String[] args){
        /*
        6️⃣ Given:
           String s = "Kalyani";
           Output: ialyanK
         */

        String s = "Kalyani";

        if(s.length() > 1){

            // Last character
            char last = s.charAt(s.length()-1);

            // Middle part (excluding first and last)
            String middle = s.substring(1, s.length() - 1);


            // First Character
            char first =  s.charAt(0);

            //Final String

            String result = last + middle + first;

            System.out.print(result);

        }
        else{
            // If string has only 1 character
            System.out.println(s);

        }
    }
}
