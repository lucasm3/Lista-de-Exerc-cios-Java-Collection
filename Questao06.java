import java.util.HashSet;

public class Questao06 {
    public static void main(String[] args) {
        HashSet<String> cidades = new HashSet<>();
        cidades.add("São Paulo");
        cidades.add("Rio de Janeiro");
        cidades.add("Belo Horizonte");
        cidades.add("Curitiba");
        cidades.add("Porto Alegre");

        for (String cidade : cidades) {
            System.out.println(cidade);
        }
    }
}