import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class DiagonalDifference {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(bufferedReader.readLine().trim());
        List<List<Integer>> arr = new ArrayList<>();
        IntStream.range(0, n).forEach(i -> {
            try {
                arr.add(Stream.of(bufferedReader.readLine().trim().split(" ")).map(Integer::parseInt).collect(Collectors.toList()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        int sumIequalJ = 0;
        int sumIplusJequalsN= 0;
//        int answer = arr.get(0).get(0);
        for (int i = 0; i< n; i++){
            for(int j= 0; j< n; j++){
                if(i == j)
                    sumIequalJ= sumIequalJ + arr.get(i).get(j);
                if(i+j == n-1)
                    sumIplusJequalsN=sumIplusJequalsN+ arr.get(i).get(j);
            }
        }
        System.out.println(Math.abs(sumIequalJ-sumIplusJequalsN));

    }
}
