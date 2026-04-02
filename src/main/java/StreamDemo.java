import java.util.stream.Collectors;
import java.util.*;

class Transaction  {
    private double amount;
    private String user;

    public Transaction(String user, double amount) {
         this.user = user;
         this.amount= amount;
    } 

    public String getUser() {
         return this.user; 
    }

    public double getAmount() {
         return this.amount; 
    }

    @Override
    public String toString() {
        return "Transaction [user=" + user + ", amount=" + amount + "]";
    }

}


public class StreamDemo {

    public static void findDuplicates() {

        // ["apple","banana","apple","orange","banana"]
        // Output:
        // ["apple","banana"]

        List<String> fruits = List.of("apple", "banana", "apple", "orange", "banana");

        fruits.stream()
                .collect(Collectors.groupingBy(w -> w, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(pair -> pair.getValue() > 1)
                .map(pair -> pair.getKey())
                .forEach(System.out::println);

    }


    public static  void countWords() {
        List<String> words = List.of("apple", "apple",  "banana", "apple", "orange", "banana");

        words
        .stream()
        .collect(Collectors.groupingBy(w->w, Collectors.counting()))
        .entrySet()
        .stream()
        .sorted(Comparator.comparing(pair-> pair.getKey()))
        .forEach(pair ->  System.out.println(pair.getKey()+":" + pair.getValue()));
    }

    public static void findFirstNonRepeatedChar() { 
        
        String result = "swiss"
              .chars()
              .mapToObj(c -> "" + (char) c)
              .collect(Collectors.groupingBy(w -> w, LinkedHashMap::new, Collectors.counting()))
              .entrySet()
              .stream()
              .filter(pair -> pair.getValue() == 1)
              .map(pair -> pair.getKey())
              .findFirst()
              .orElse("");

              System.out.println(result);

    }

    public static void mergeWithoutDuplicates() { 
        
         List<Integer>  list1= List.of(1,2,3);
         List<Integer>  list2= List.of(3,4,5);
       
         List<List<Integer>>  combined = List.of(list1, list2);  
         combined.stream().flatMap(l-> l.stream()).distinct().forEach(System.out::println);
    }

    public static void sum() {
         List<Integer> numbers = List.of(1,2,3,4,5);
         System.out.println(
            numbers
            .stream()
            .reduce(0, (a,b)-> a+b)
        );
    }

    public static void findTop3() {
        List<Integer> list = List.of(3,10,7,20,5);
        List<Integer> result = list
        .stream()
        .sorted(Comparator.reverseOrder())
        .limit(3)
        .collect(Collectors.toList());

        System.out.println(result); 

    }

    public static  void groupTransactions() {
        List<Transaction> transactions = List.of(
            new Transaction("Alice", 50),
            new Transaction("Bob", 70),
            new Transaction("Alice", 100)
         );

         Map<String, List<Double>> result = transactions
            .stream()
            .collect(Collectors.groupingBy(Transaction::getUser, Collectors.mapping(Transaction::getAmount, Collectors.toList())));

            System.out.println(result);

    }

    public static void findMaxTransaction() {
         List<Transaction> transactions = List.of(
            new Transaction("Alice", 50),
            new Transaction("Bob", 70),
            new Transaction("Alice", 100)
         );

         Transaction result = transactions.stream().max(Comparator.comparing(Transaction::getAmount)).orElse(null);
        
        if (result !=null) {
            System.out.println(result); 
        }
    }

    public static void  reverseString() {
         String reversed = "Hello"
           .chars()
           .mapToObj(c-> ""+ (char) c)
           .reduce("", (a,b)-> b+a); 
           System.out.println(reversed);
    } 


    public static void reverseWords() {
        String sentence ="Hello the world!";
        String result = Arrays.stream(sentence.split(" ")).reduce("", (a,b)-> b+ " "+ a);
        System.out.println(result); 
    }

    public static void countVowels() {
        List<Character> vowels= List.of('a', 'e', 'i', 'o', 'u');
        long result = "interview".chars().mapToObj(c->(char)c).filter(c-> vowels.contains(c)).count();
     System.out.println(result);
    }

    public static void main(String[] args) {
        findDuplicates();
        countWords();
        findFirstNonRepeatedChar();
        mergeWithoutDuplicates();
        sum(); 
        findMaxTransaction();
        findTop3();
        groupTransactions();
        reverseString(); 
        reverseWords();
        countVowels();
    }
}
