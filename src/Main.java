import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

        EighteenthHomeTaskUser user = new EighteenthHomeTaskUser("Any");
        String resultOfOptional = Optional.ofNullable(user.getName())
                .filter(s -> !s.isEmpty())
                .orElse("DEFAULT");
        System.out.println(resultOfOptional);

    }
}
