import java.util.List;
import java.util.stream.Stream;

public class DeveloperMain {
    public static void main(String[] args) {
        List<Developer> developers = List.of(
                new Developer("Andry", 2),
                new Developer("Many", 238),
                new Developer("Rohn", 16),
                new Developer("Anny", 816),
                new Developer("Ashley", 17)
        );
        Stream<Developer> developerStream = developers.stream()
                .filter(d -> d.getID() > 10 && d.getName().startsWith("An"));
        developerStream.forEach(System.out::println);
    }
}
