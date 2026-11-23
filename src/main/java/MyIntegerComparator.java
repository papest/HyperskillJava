import java.util.Comparator;
import java.util.List;

class MyIntegerComparator implements Comparator<Integer> {

    @Override
    public int compare(Integer o1, Integer o2) {
        return (Math.floorMod(o1, 2) - Math.floorMod(o2, 2)) == 0 ? o1 % 2 == 0 ? Integer.compare(o2, o1) : Integer.compare(o1, o2) : o1 % 2 == 0 ? 1 : -1;
    }
}

class Utils {

    public static List<Integer> sortOddEven(List<Integer> numbers) {
        return numbers.stream().sorted(new MyIntegerComparator()).toList();
    }
}

