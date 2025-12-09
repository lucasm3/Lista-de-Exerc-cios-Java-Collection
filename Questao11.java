import java.util.HashMap;

class Pessoa {
    String nome;
    int idade;

    Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    @Override
    public String toString() {
        return nome + " (" + idade + " anos)";
    }
}

public class Questao11 {
    public static void main(String[] args) {
        HashMap<String, Pessoa> mapa = new HashMap<>();
        mapa.put("João", new Pessoa("João", 25));
        mapa.put("Maria", new Pessoa("Maria", 30));
        mapa.put("Carlos", new Pessoa("Carlos", 35));

        for (String nome : mapa.keySet()) {
            System.out.println(nome + " -> " + mapa.get(nome));
        }
    }
}