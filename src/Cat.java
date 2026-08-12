public class Cat implements AnimalBehaviour {

    @Override
    public String eat() {
        return "cat food";
    }

    @Override
    public String sleep() {
        return "cat sleeps";
    }

    @Override
    public String makeSound() {
        IO.println("Meow");
        return "Meow";
    }
}
