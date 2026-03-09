package learnCode;

public interface Foo {

    void printName();

    /**
     *
     * @implSpec
     * getName()으로 받은 문자를 대문자로 치환하여 출력한다.
     * **/
    default void printNameUpperCase(){
        System.out.println(getName().toUpperCase());

    }

    String getName();

}
