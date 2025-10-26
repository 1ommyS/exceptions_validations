public class Dog extends AbstractAnimal{
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    @Override
    void eat() {

    }
}
