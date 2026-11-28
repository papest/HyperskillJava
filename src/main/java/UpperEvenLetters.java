import java.util.Scanner;
public class UpperEvenLetters {
    public static String upperEvenLetters(String message) {
        char[] arr = message.toCharArray();
        for (int i = 0; i < arr.length; i += 2) {
            arr[i] = Character.toUpperCase(arr[i]);
        }
        return new String(arr);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String message = scanner.next();

        System.out.println(upperEvenLetters(message));
    }
}