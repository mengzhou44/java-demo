import java.util.List;

interface Animal {
    void eat();
}

class Dog implements Animal {

      @Override
      public void eat() {
        System.out.println("Dog is eating");
      }
}

class Cat implements Animal {

      @Override
      public void eat() {
        System.out.println("Cat is eating");
      }
}

public class PolymorphismDemo {

     public static void main(String[] args) {
     
       List<Animal> animals = List.of(new Dog(), new Cat());
       for (Animal animal : animals) {
        animal.eat();
       }

     }

}