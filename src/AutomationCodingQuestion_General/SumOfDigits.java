package AutomationCodingQuestion_General;

public class SumOfDigits {
    public static void main(String[] args){
        int num = 12345;
        int sum = 0;
        while(num>0){
            sum += num%10;
            num = num/10;
        }
        System.out.println("Sum of digits is: " + sum);
    }

    //num % 10 is paired with integer division (num / 10).
    //While the modulo operator gets the last digit, integer division chops the last digit off.
    //the expression num % 10 uses the modulo operator (%) to find the remainder when a variable num is divided by 10.
    // In practice, this operation extracts the very last digit (the units digit) of any positive base-10 integer.
}
