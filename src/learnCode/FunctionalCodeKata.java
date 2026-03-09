package learnCode;

import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class FunctionalCodeKata {

    public FunctionalCodeKata(){
        Function<Integer, String> inToString = (i) -> "number";

        Greeting greeting = new Greeting();
        greeting.hello("");

        Supplier<Greeting> newGreeting = Greeting::new;

        Greeting testGreeting = newGreeting.get();


        UnaryOperator<String> hi = Greeting::hi;
        hi.apply("이름");


        Function<String, Greeting> djGreeting = Greeting::new;
        Greeting djGreet = djGreeting.apply("dj");
        System.out.println(djGreet.getName());

        String[] names = {"test","dj","alp"};
        Arrays.sort(names, String::compareToIgnoreCase);
    }
}
