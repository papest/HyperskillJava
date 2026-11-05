import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

class PrintDuplicates {

    private static void printDuplicate(int[] map) {
        System.out.println(Arrays.stream(map)
                .boxed()
                .collect(Collectors.toMap(i -> i, i -> 1, Integer::sum, HashMap::new))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .sorted()
                .mapToInt(Integer::valueOf)
                .mapToObj(Integer::toString)
                .collect(Collectors.joining(" ")));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] map = new int[n];
        for (int i = 0; i < n; ++i) {
            map[i] = scanner.nextInt();
        }
        printDuplicate(map);
    }
}
