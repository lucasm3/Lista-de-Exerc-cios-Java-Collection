import java.util.LinkedHashMap;

public class Questao18 {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> mapa = new LinkedHashMap<>();
        mapa.put("João", 25);
        mapa.put("Maria", 30);
        mapa.put("Carlos", 35);
        mapa.put("Ana", 28);
        mapa.put("Pedro", 40);

        String primeiraChave = mapa.keySet().iterator().next();
        mapa.remove(primeiraChave);

        System.out.println(mapa);
    }
}