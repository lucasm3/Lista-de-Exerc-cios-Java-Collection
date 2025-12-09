import java.util.HashMap;

public class Questao20 {
    public static void main(String[] args) {
        HashMap<Integer, String> dias = new HashMap<>();
        dias.put(1, "Domingo");
        dias.put(2, "Segunda-feira");
        dias.put(3, "Terça-feira");
        dias.put(4, "Quarta-feira");
        dias.put(5, "Quinta-feira");

        dias.put(3, "Quarta-feira");

        System.out.println(dias);
    }
}