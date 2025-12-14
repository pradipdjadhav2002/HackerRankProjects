import java.io.*;

public class TimeConversion {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        String time = bufferedReader.readLine().trim();

        String hour = time.substring(0, 2);
        String rest = time.substring(2, time.length() - 2);

        if (time.contains("AM") && hour.equals("12")) {
            // 12 AM case
            System.out.println("00" + rest);
        }
        else if (time.contains("AM")) {
            // AM but not 12
            System.out.println(hour + rest);
        }
        else if (time.contains("PM") && hour.equals("12")) {
            // 12 PM case
            System.out.println(hour + rest);
        }
        else {
            // PM but not 12
            int h = Integer.parseInt(hour) + 12;
            System.out.println(h + rest);
        }
    }
}
