package collections;

public class ArrayListDriver {
    public static void main(String[] args) {

        // Create custom ArrayList of Integers
        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("===== Testing Custom ArrayList =====");

        // Test add(E)
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println("After adding elements: " + list);

        // Test add(index, E)
        list.add(1, 15);
        System.out.println("After inserting 15 at index 1: " + list);

        // Test get(index)
        System.out.println("Element at index 2: " + list.get(2));

        // Test indexOf() and lastIndexOf()
        System.out.println("Index of 20: " + list.indexOf(20));
        System.out.println("Last index of 20: " + list.lastIndexOf(20));

        // Test contains()
        System.out.println("Contains 30? " + list.contains(30));
        System.out.println("Contains 100? " + list.contains(100));

        // Test remove(E)
        list.remove(Integer.valueOf(15));
        System.out.println("After removing element 15: " + list);

        // Test remove(index)
        list.remove(1);
        System.out.println("After removing element at index 1: " + list);

        // Test addAll()
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(100);
        list2.add(200);
        list.addAll(list2);
        System.out.println("After adding all from list2: " + list);

        // Test retainAll()
        ArrayList<Integer> list3 = new ArrayList<>();
        list3.add(10);
        list3.add(100);
        list.retainAll(list3);
        System.out.println("After retaining common elements with list3: " + list);

        // Test isEmpty()
        System.out.println("Is list empty? " + list.isEmpty());
        System.out.println("Is list2 empty? " + list2.isEmpty());

        // Test size()
        System.out.println("Size of list: " + list.size());

        // Test clear()
        list.clear();
        System.out.println("After clear(): " + list);
        System.out.println("Is list empty after clear()? " + list.isEmpty());

        System.out.println("===== Testing Completed Successfully =====");
    }
}
