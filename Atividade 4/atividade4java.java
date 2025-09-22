import java.util.*;

class Livro {
    String titulo;
    String autor;
    int anoPublicacao;
    Livro(String t, String a, int ano) {
        titulo = t;
        autor = a;
        anoPublicacao = ano;
    }
}

public class Livros {
    public static void main(String[] args) {
        List<Livro> lista = new ArrayList<>();
        lista.add(new Livro("Clean Code", "Robert C. Martin", 2008));
        lista.add(new Livro("Effective Java", "Joshua Bloch", 2018));
        lista.add(new Livro("Algoritmos", "Sedgewick", 2011));
        for (Livro l : lista) {
            System.out.println(l.titulo);
        }
    }
}
