import java.util.ArrayList;
import java.util.Collections;

public class Questao04 {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(23);
        numeros.add(1);
        numeros.add(45);
        numeros.add(12);
        numeros.add(7);

        Collections.sort(numeros);
        System.out.println(numeros);
    }
}