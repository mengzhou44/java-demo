import java.util.function.Consumer;

@FunctionalInterface
interface Greeting {
     void sayHello(String name);
}


@FunctionalInterface
interface Calc {
    int add(int a, int b);
}

public class LambdaDemo {

    public static void main(String[] args) {
         Calc calc = (a, b) -> a + b;

         System.out.println(calc.add(1, 2));

         Greeting greeting = (String name) -> System.out.println("Hello, " + name);

         greeting.sayHello("Meng");

         Consumer<String> consumer =  new Consumer<>() {
            @Override
            public void accept(String s) {
                System.out.println("Hello, " + s);
            }
         };

         consumer.accept("Meng");

    }
    
}
