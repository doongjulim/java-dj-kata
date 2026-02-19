import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("dj");
        names.add("whiteship");
        names.add("toby");
        names.add("foo");

        names.forEach(System.out::println);

        Spliterator<String> spliterator = names.spliterator();
        Spliterator<String> spliterator1 = spliterator.trySplit();
        while (spliterator.tryAdvance(System.out::println));
        System.out.println("=========================");
        while (spliterator1.tryAdvance(System.out::println));

        names.removeIf(s -> s.startsWith("k"));
        names.forEach(System.out::println);


        Comparator<String> comparatorToIgnoreCase = String::compareToIgnoreCase;
        names.sort(comparatorToIgnoreCase.reversed());
    }
}