public abstract class AbstractAnimal {
    String name;
    int age;

    public AbstractAnimal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    abstract void eat();

    void sleep() {
        System.out.println("я сплю");
    }
}
