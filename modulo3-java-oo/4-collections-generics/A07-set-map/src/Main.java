import java.util.*;

public class Main {
    public static void main(String[] args) {

        // [SETS]
        Set<String> hashSet = new HashSet<>();
        Set<String> linkedHashSet = new LinkedHashSet<>();
        Set<String> treeSet = new TreeSet<>();

        // Não garante ordem garante ordem
        hashSet.add("Leandro");
        hashSet.add("Maria");
        hashSet.add("João");
        hashSet.add("Maria");
        // Mantém a ordem em q foram inseridos
        linkedHashSet.add("Leandro");
        linkedHashSet.add("Maria");
        linkedHashSet.add("João");
        linkedHashSet.add("Maria");
        // Ordena os elementos
        treeSet.add("Leandro");
        treeSet.add("Maria");
        treeSet.add("João");
        treeSet.add("Maria");

        System.out.println("HashSet: " + hashSet);
        System.out.println("LinkedHashSet: " + linkedHashSet);
        System.out.println("TreeSet: " + treeSet);


        // [MAPS]
        Map<Integer, String> hashMap = new HashMap<>();
        Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
        Map<Integer, String> treeMap = new TreeMap<>();

        // Não garante ordem
        hashMap.put(3, "João");
        hashMap.put(1, "Leandro");
        hashMap.put(2, "Maria");

        // Mantém ordem de inserção das chaves
        linkedHashMap.put(3, "João");
        linkedHashMap.put(1, "Leandro");
        linkedHashMap.put(2, "Maria");

        // Ordena os elementos
        treeMap.put(3, "João");
        treeMap.put(1, "Leandro");
        treeMap.put(2, "Maria");

        System.out.println("\nHashMap: " + hashMap);
        System.out.println("LinkedHashMap: " + linkedHashMap);
        System.out.println("TreeMap: " + treeMap);
    }
}