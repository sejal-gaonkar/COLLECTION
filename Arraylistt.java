import java.util.ArrayList;

public class Arraylistt {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();

        // Add 5 marks
        marks.add(85);
        marks.add(90);
        marks.add(76);
        marks.add(88);
        marks.add(95);

        System.out.println("Initial marks: " + marks);

        // Insert a mark at a specified position (index 2 here)
        marks.add(2, 80);
        System.out.println("After inserting at index 2: " + marks);

        // Update one mark (update index 3 to 92)
        marks.set(3, 92);
        System.out.println("After updating index 3: " + marks);

        // Remove a mark using index
        marks.remove(2);
        System.out.println("After removing index 2: " + marks);

        // Print size of list
        System.out.println("Size of list: " + marks.size());

        // Check whether a mark exists
        System.out.println("Does 90 exist? " + marks.contains(90));
    }
}
