import java.util.ArrayList;

public class ArrayListUnderstanding {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println("ArrayList after adding elements: " + numbers);

        System.out.println("Element at index 2: " + numbers.get(2));

        numbers.set(1, 25); 
        System.out.println("ArrayList after updating index 1: " + numbers);

        numbers.remove(3); 
        System.out.println("ArrayList after removing element at index 3: " + numbers);

        System.out.println("Size of ArrayList: " + numbers.size());

        System.out.println("Traversing ArrayList:");
        for (int num : numbers) {
            System.out.println(num);
        }

        System.out.println("Traversing using traditional for loop:");
        for (int i = 0; i < numbers.size(); i++) {
            System.out.println("Element at index " + i + ": " + numbers.get(i));
        }
    }
}
