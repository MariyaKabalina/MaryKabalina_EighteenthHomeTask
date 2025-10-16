import java.util.List;
import java.util.stream.Stream;

public class PracticeSecond {
    public static void main(String[] args) {
        List<String> lines = List.of("Апокалипсис", "метафора", "альянс", "стратегия", "Армагедон", "биосфера");
        Stream<String> wordsStream = lines.stream().filter(e ->e.matches("^[A-ZА-Я].*"));
        wordsStream.forEach(System.out::println);
    }

}
