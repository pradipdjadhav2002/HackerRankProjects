package implementation;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class GradingStudents {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(bufferedReader.readLine().trim());
        List<Integer> gradeArr = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int marks = Integer.parseInt(bufferedReader.readLine().trim());
            gradeArr.add(marks);
        }
        for (int j = 0; j < n; j++) {
            if (gradeArr.get(j) < 38)
                System.out.println(gradeArr.get(j));
            else if (gradeArr.get(j) % 5 >= 3)
                System.out.println(gradeArr.get(j)+ 5 - (gradeArr.get(j)%5));
            else
                System.out.println(gradeArr.get(j));
        }
    }
}