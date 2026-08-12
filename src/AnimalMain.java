import java.util.ArrayList;
import java.util.List;

public class AnimalMain {


    static void main(){
        List<AnimalBehaviour> list = new ArrayList<>();

        Dog d = new Dog();
        Cat c = new Cat();

        list.add(d);
        list.add(c);

        for(AnimalBehaviour A : list) {
            A.makeSound();
        }

    }
}
