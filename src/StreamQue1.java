import java.util.ArrayList;
import java.util.List;
import java.util.stream.*;
import java.io.*;
import java.util.*;

public class StreamQue1 {
    public static void main(String[] args){

        List<Double> num = new ArrayList<Double>();
        num.add(3.8);
        num.add(6.5);
        num.add(5.5);

        System.out.println(num);
        double ans = num.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
        System.out.println(ans);

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        double ans1 = numbers.stream().mapToInt(Integer::intValue).average().orElse(0);
        System.out.println(ans1);

        int sum = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);
    }
}
