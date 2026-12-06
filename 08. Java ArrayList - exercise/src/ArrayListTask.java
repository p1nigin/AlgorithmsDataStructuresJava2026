
import java.util.ArrayList;
import java.util.Collections;

public class ArrayListTask {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");
        colors.add("Black");
        System.out.println("1. Colors: " + colors);
        System.out.println("\n2. Iterating through elements:");
        for (String color : colors) {
            System.out.println(color);
        }
        colors.add(0, "White");
        System.out.println("\n3. After inserting: " + colors);
        System.out.println("\n4. Element at index 2: " + colors.get(2));
        colors.set(1, "Purple");
        System.out.println("\n5. After updating: " + colors);
        colors.remove(2);
        System.out.println("\n6. After removing third element: " + colors);
        System.out.println("\n7. Is Green in the list? " + colors.contains("Green"));
        Collections.sort(colors);
        System.out.println("\n8. Sorted list: " + colors);
        ArrayList<String> copiedColors = new ArrayList<>(colors);
        System.out.println("\n9. Copied list: " + copiedColors);
        Collections.reverse(colors);
        System.out.println("\n10. Reversed list: " + colors);
        System.out.println("\n11. Are lists equal? " + colors.equals(copiedColors));
        copiedColors.clear();
        System.out.println("\n12. Copied list after clearing: " + copiedColors);
        System.out.println("\n13. Is copied list empty? " + copiedColors.isEmpty());
        colors.ensureCapacity(20);
        System.out.println("\n14. Capacity increased to at least 20");
        colors.trimToSize();
        System.out.println("\n15. Capacity trimmed to current size");
    }
}
