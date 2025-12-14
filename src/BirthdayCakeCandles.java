import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BirthdayCakeCandles {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(bufferedReader.readLine().trim());
        String[] arr = bufferedReader.readLine().trim().split(" ");
        long max = Long.MIN_VALUE;
        long count = 0;
        for(String element: arr){
            long num = Long.parseLong(element);
            if(max==num)
                count+=1;
            if(max<num){
                count=1;
                max = num;
            }
        }
        System.out.println(count);
    }
}
