import java.util.Map;
import java.util.TreeMap;

public class Questao10 {
    public static void main(String[] args) {
        TreeMap<String, Integer> pessoas = new TreeMap<>();
        pessoas.put("Carlos", 35);
        pessoas.put("Ana", 22);
        pessoas.put("João", 25);
        pessoas.put("Maria", 30);
        pessoas.put("Beatriz", 27);

        for (Map.Entry<String, Integer> entry : pessoas.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}