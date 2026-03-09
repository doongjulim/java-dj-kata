package learnCode;

public class DefaultFoo implements Foo{

    String name;

    @Override
    public void printNameUpperCase() {
        System.out.println(getName().toUpperCase());
    }

    public DefaultFoo(String name){
        this.name = name;
    }
    @Override
    public void printName(){
        System.out.println(this.name);
    }

    @Override
    public String getName() {
        return this.name;
    }
}
