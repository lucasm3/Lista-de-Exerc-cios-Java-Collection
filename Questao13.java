import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Pessoa2 {
    String nome;
    int idade;

    Pessoa2(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    @Override
    public String toString() {
        return nome + " (" + idade + " anos)";
    }
}

public class Questao13 {
    public static void main(String[] args) {
        ArrayList<Pessoa2> pessoas = new ArrayList<>();
        pessoas.add(new Pessoa2("Carlos", 35));
        pessoas.add(new Pessoa2("Ana", 22));
        pessoas.add(new Pessoa2("João", 25));

        Collections.sort(pessoas, Comparator.comparingInt(p -> p.idade));

        for (Pessoa2 p : pessoas) {
            System.out.println(p);
        }
    }
}