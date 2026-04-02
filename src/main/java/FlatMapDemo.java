import java.util.Arrays;
import java.util.List;
 
public class FlatMapDemo {
    public static void main(String[] args) {
        List<String> sentences = List.of("Hello World", "Java Stream");

         sentences
        .stream()
        .flatMap(
            words-> Arrays.stream(words.split(" ")))
        .forEach(System.out::println);
    
       
    }
}
