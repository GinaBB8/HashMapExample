
// java
import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
   static void main() {
        Map<String, Integer> animalCounts = new HashMap<>(32);

        animalCounts.put("cat", 2);
        animalCounts.put("dog", 1);
        animalCounts.put("fish", 4);

        animalCounts.merge("cat", 1, Integer::sum); // increment cat
        animalCounts.computeIfAbsent("rabbit", k -> 1);

        animalCounts.forEach((k, v) -> System.out.println(k + " -> " + v));
    }
}
