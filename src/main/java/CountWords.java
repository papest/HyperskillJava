import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

class CountWords {
   public static void main(String[] args) throws IOException {
       BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
       long count = reader.lines().flatMap(i -> Arrays.stream(i.split("\\s+"))).filter(s -> !s.isEmpty()).count();
       System.out.println(count);
       reader.close();
    }
}