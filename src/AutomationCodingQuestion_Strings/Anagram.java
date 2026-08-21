package AutomationCodingQuestion_Strings;
import java.util.Arrays;

public class Anagram {
    public static void main(String[] args){

        String str1 = "listen";
        String str2 = "silent";

        char[] a = str1.toCharArray();
        char[] b = str2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        System.out.println(Arrays.equals(a,b));


//        Two strings are called anagrams when they contain the same characters with the same frequency, but the order can be different.
//        Examples:
//        listen  → silent   ✅ Anagram
//        race    → care     ✅ Anagram
//        hello   → world    ❌ Not anagram
//
//        The core difference is that == is an operator used for reference (memory address) comparison, whereas .equals()
//        is a method used for content (value) equality comparison.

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
}
