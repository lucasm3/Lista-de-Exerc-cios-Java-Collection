import java.util.ArrayList;

public class Questao02 {
    public static void main(String[] args) {
        ArrayList<Integer> lista = new ArrayList<>();
        lista.add(10);
        lista.add(20);
        lista.add(30);
        lista.add(40);
        lista.add(50);

        lista.remove(Integer.valueOf(30));
        System.out.println(lista);
    }
}