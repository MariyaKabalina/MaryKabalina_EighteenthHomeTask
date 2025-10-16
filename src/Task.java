import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;

public class Task {
    public static void main(String[] args) {
        ArrayList<Integer> integerArrayList = new ArrayList<>(Arrays.asList(1, 1, 5, 55, 55, 6, 9, 0, 10, 10, 17));
        int sum = integerArrayList.stream()
                .distinct()
                .filter(v -> v % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("Сумма оставшихся элементов " + "= " + sum);
    }
}
