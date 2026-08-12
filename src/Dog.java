public class Dog implements AnimalBehaviour  {

    /*task 424*/
      private int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            this.age = 0;
        }
    }

    /*task 422*/
    @Override
    public String eat() {
        return "Dog eat";
    }

    @Override
    public String sleep() {
        return "Dog sleeps";
    }

    @Override
    public String makeSound() {
        IO.println("Bark");
        return "Bark";
    }
}
