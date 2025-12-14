import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.Buffer;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PlusMinus {
    public static void main(String args[]) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(bufferedReader.readLine().trim());
        List<Integer> arr = Stream.of(bufferedReader.readLine().trim().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        int positiveCount = 0;
        int negativeCount = 0;
        int zeroCount = 0;
        for(int i = 0; i< n; i++){
            if(arr.get(i)>0)
                positiveCount= positiveCount+1;
            else if(arr.get(i)<0)
                negativeCount+=1;
            else
                zeroCount+=1;
        }
        // Calculate ratios
        double posRatio = (double) positiveCount / n;
        double negRatio = (double) negativeCount / n;
        double zeroRatio = (double) zeroCount / n;

        // Print ratios with 6 decimal places
        System.out.printf("%.6f%n", posRatio);
        System.out.printf("%.6f%n", negRatio);
        System.out.printf("%.6f%n", zeroRatio);
    }
}
