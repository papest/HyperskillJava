import java.util.*;
import java.util.stream.Collectors;

public class TwoArraysIntersection {
    private static void printCommon(int[] firstArray, int[] secondArray) {
        HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        for (int j : firstArray) {
            map.put(j, 1);
        }
        for (int j : secondArray) {
            if (map.containsKey(j)) {
                list.add(j);
            }
        }
        Collections.sort(list);
        System.out.println(list.stream().distinct().map(String::valueOf).collect(Collectors.joining(" ")));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] firstArray = new int[n];
        int[] secondArray = new int[n];
        for (int i = 0; i < n; ++i) {
            firstArray[i] = scanner.nextInt();
        }
        for (int i = 0; i < n; ++i) {
            secondArray[i] = scanner.nextInt();
        }

        printCommon(firstArray, secondArray);
    }
}