import java.util.HashMap;
import java.util.Map;

public class Questao08 {
    public static void main(String[] args) {
        HashMap<String, Integer> pessoas = new HashMap<>();
        pessoas.put("João", 25);
        pessoas.put("Maria", 30);
        pessoas.put("Carlos", 35);

        for (Map.Entry<String, Integer> entry : pessoas.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}