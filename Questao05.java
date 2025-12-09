import java.util.HashSet;

public class Questao05 {
    public static void main(String[] args) {
        HashSet<Integer> conjunto = new HashSet<>();
        conjunto.add(10);
        conjunto.add(20);
        conjunto.add(10);
        conjunto.add(30);
        conjunto.add(40);

        System.out.println(conjunto);
    }
}