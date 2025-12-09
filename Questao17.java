import java.util.HashSet;
import java.util.TreeSet;

public class Questao17 {
    public static void main(String[] args) {
        HashSet<Integer> hashSet = new HashSet<>();
        TreeSet<Integer> treeSet = new TreeSet<>();

        int[] nums = {5, 2, 9, 3, 7};
        for (int n : nums) {
            hashSet.add(n);
            treeSet.add(n);
        }

        System.out.println("HashSet: " + hashSet);
        System.out.println("TreeSet: " + treeSet);
        System.out.println("TreeSet ordena automaticamente, HashSet não.");
    }
}