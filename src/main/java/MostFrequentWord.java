import java.util.*;
import java.util.stream.Collectors;

public class MostFrequentWord {
    private static void printMostFrequentWord(String[] words) {
        Map<String, Integer> map;
        map = Arrays.stream(words)
                .collect(
                        Collectors.toMap(w -> w, w -> 1, Integer::sum, HashMap::new)
                );
        Map.Entry<String, Integer> max = map.entrySet().stream().max(Comparator.comparingInt(Map.Entry::getValue)).get();
        System.out.printf("%s %s", max.getKey(), max.getValue());

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] words = scanner.nextLine().split(" ");
        printMostFrequentWord(words);
    }
}