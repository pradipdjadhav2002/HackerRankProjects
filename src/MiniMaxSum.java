import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Arrays.stream;

public class MiniMaxSum {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        List<Integer> arr = Stream.of(bufferedReader.readLine().trim().split(" ")).map(Integer::parseInt).collect(Collectors.toList());
        int sum = 0;
        for(int i= 0; i<arr.size(); i++){
            sum = sum+arr.get(i);
        }
        int max = 0;
        int min = sum;
        for(int num: arr){
            if(max<sum-num)
                max= sum-num;
            if(min> sum-num)
                min = sum-num;
        }
        System.out.printf("%s %s",min, max);
    }

    public void optimizedSolution(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        String[] arr = bufferedReader.readLine().trim().split(" ");
        long sum = 0;
        long max = Long.MIN_VALUE;
        long min = Long.MAX_VALUE;
        for(String element: arr){
            long num = Long.parseLong(element);
            sum+=num;
            if(num>max)
                max = num;
            if(num<min)
                min = num;
        }
        System.out.printf("%s %s", sum-max, sum-min);
    }
}
