import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

public class PrintMaxKeyValue {
    private static void printMaxKey(HashMap<Integer, Integer> map) {
        System.out.println(map.get(map.keySet().stream().max(Comparator.naturalOrder()).get()));
    }

    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();

        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        for (int i = 0; i < n; ++i) {
            map.put(scanner.nextInt(), scanner.nextInt());
        }

        printMaxKey(map);
    }
}
