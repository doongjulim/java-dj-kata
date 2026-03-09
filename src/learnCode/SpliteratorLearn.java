package learnCode;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Spliterator;

public class SpliteratorLearn {

    public void spliterator(){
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
