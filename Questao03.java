import java.util.ArrayList;

public class Questao03 {
    public static void main(String[] args) {
        ArrayList<String> frutas = new ArrayList<>();
        frutas.add("maçã");
        frutas.add("banana");
        frutas.add("laranja");
        frutas.add("abacaxi");

        int indice = frutas.indexOf("banana");
        if (indice != -1) {
            System.out.println("Banana encontrada no índice: " + indice);
        } else {
            System.out.println("Banana não encontrada.");
        }
    }
}