import java.util.HashMap;

public class Questao09 {
    public static void main(String[] args) {
        HashMap<String, Integer> pessoas = new HashMap<>();
        pessoas.put("João", 25);
        pessoas.put("Maria", 30);
        pessoas.put("Carlos", 35);

        String nome = "João";
        System.out.println("Idade de " + nome + ": " + pessoas.get(nome));
    }
}