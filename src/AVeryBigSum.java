import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.Stream;

public class AVeryBigSum {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        int arrCount = Integer.parseInt(bufferedReader.readLine().trim());
        List<Long> array = Stream.of(bufferedReader.readLine().trim().split(" "))
                .map(Long::parseLong)
                .toList();
        Long sum = 0L;
        for(int i= 0; i<arrCount; i++){
            sum = sum + array.get(i);
        }
        System.out.println(sum);
    }
}
