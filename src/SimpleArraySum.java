import java.io.*;
import java.util.List;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

public class SimpleArraySum {
    public static void main (String[] args) throws IOException {
        BufferedReader bufferedReader  = new BufferedReader(new InputStreamReader(System.in));
        int arrCount = Integer.parseInt(bufferedReader.readLine().trim());
//        System.out.printf("length of array: %d\nEnter the elements of array: ", arrCount);
        List<Integer> ar = Stream.of(bufferedReader.readLine().trim().split(" "))
                .map(Integer::parseInt)
                .toList();
//        System.out.println(ar);
        int sum =0;
        for(int i = 0; i< ar.size(); i++){
            sum = sum+ar.get(i);
        }
        System.out.println(sum);
//        bufferedWriter.newLine();
        bufferedReader.close();
//        bufferedWriter.close();
    }
}
