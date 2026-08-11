public class Question2 {
    public static void main(String[] args){

        /*
        4️⃣ Given:
            String data = "Kalyani Lives in Pune";
            Output: K L in Pune
         */
        String data = "Kalyani Lives  in Pune";

        for(int i = data.length()-1; i>=0; i--){
            System.out.print(data.charAt(i));
        }

        System.out.println();

        String[] str = data.split(" ");

        //str[] = [Kalyani Lives in Pune];

        if(str.length >= 2) {
            String ans = str[0].charAt(0) + " " + str[1].charAt(0);


            for (int i = 2; i < str.length; i++) {
                ans += " " + str[i];
            }
            System.out.println(ans);
        }
        else {
            System.out.println("Not enough words in the input.");
        }
    }
}
