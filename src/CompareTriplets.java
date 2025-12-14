import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.Stream;

public class CompareTriplets {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        List<Integer> aliceArray = Stream.of(bufferedReader.readLine().trim().split(" "))
                .map(Integer::parseInt)
                .toList();
        List<Integer> bobArray = Stream.of(bufferedReader.readLine().trim().split(" "))
                .map(Integer::parseInt)
                .toList();
        Integer aliceCount =0;
        Integer bobCount = 0;
        for(int i= 0; i < aliceArray.size(); i++){
            if(aliceArray.get(i)> bobArray.get(i)){
                aliceCount++;
            }else if (aliceArray.get(i)<bobArray.get(i)){
                bobCount++;
            }
        }
        System.out.println(aliceCount+" "+ bobCount);
    }
}
