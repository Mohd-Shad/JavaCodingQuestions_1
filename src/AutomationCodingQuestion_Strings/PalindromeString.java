package AutomationCodingQuestion_Strings;

public class PalindromeString {
    //A palindrome string is a sequence of characters that reads the same forward and backward (for example, "racecar" or "madam")
    public static void main(String[] args){
        String str = "madam";
        String rev = "";
        for(int i = str.length()-1; i >= 0; i--){
            rev = rev + str.charAt(i);
        }
        if(rev.equals(str)){
            System.out.println("Given String is Palindrome: " + rev);
        }
        else{
            System.out.println("Given String is not Palindrome: " + rev);
        }


    }

//    The core difference is that == is an operator used for reference (memory address) comparison, whereas .equals()
//    is a method used for content (value) equality comparison.

//        String s1 = "Hello";                  // Stored in the String Constant Pool
//        String s2 = "Hello";                  // Points to the existing "Hello" in the pool
//        String s3 = new String("Hello");      // Explicitly creates a new object in Heap memory
//
//        Reference Comparison (==)
//        System.out.println(s1 == s2);         // true  -> Both point to the exact same pool address
//        System.out.println(s1 == s3);         // false -> Different memory locations, despite same content
//
//        Content Comparison (.equals())
//        System.out.println(s1.equals(s3));    // true  -> The character sequences inside are identical
}
