import java.util.*;
import java.util.stream.Collectors;

public class PrintMode {
    private static void printMode(int[] map) {
        Map<Integer, Integer> hashMap = Arrays
                .stream(map)
                .boxed()
                .collect(Collectors.toMap(i -> i, i -> 1, Integer::sum, HashMap::new));
        hashMap.entrySet().stream()
                .max(Comparator.comparingInt(Map.Entry::getValue))
                .ifPresent(e -> System.out.printf("%s %s", e.getKey(), e.getValue()));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] map = new int[n];
        for (int i = 0; i < n; ++i) {
            map[i] = scanner.nextInt();
        }

        printMode(map);
    }
}