import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ReverseNumber {

    public static int reverseNumber(int num) {
        int reversed = 0;
        while (num != 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }
        return reversed;
    }

    public static void main(String[] args) {
        int number = 12345; // Example number to reverse
        int reversedNumber = reverseNumber(number);
        System.out.println("Original Number: " + number);
        System.out.println("Reversed Number: " + reversedNumber);
        System.out.println(findThePairs());
    }


    /*
     * i have a bucket, once its full, i have to count, how many pairs present in the bucket,
     * take example i have 13 balls, in which
     * red=4, blue= 2, yellow=3, green=2, pink=2
     * */
    public static int findThePairs() {

        return Stream.of(
                        "red", "red", "red", "red","red","red",
                        "blue", "blue",
                        "yellow", "yellow", "yellow",
                        "green", "green",
                        "pink", "pink"
                )
                .collect(Collectors.groupingBy(String::toLowerCase, Collectors.counting()))
                .values()
                .stream()
                .mapToInt(n -> (int) (n / 2))
                .sum();
    }
}
