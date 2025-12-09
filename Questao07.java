import java.util.HashSet;

public class Questao07 {
    public static void main(String[] args) {
        HashSet<Integer> conjunto = new HashSet<>();
        conjunto.add(5);
        conjunto.add(10);
        conjunto.add(15);
        conjunto.add(20);
        conjunto.add(25);

        if (conjunto.contains(15)) {
            System.out.println("Número 15 está presente.");
        } else {
            System.out.println("Número 15 não está presente.");
        }
    }
}