import java.util.*;

class Autor {
    private String nome;
    public Autor(String nome) { this.nome = nome; }
    public String getNome() { return nome; }
}

class Cliente {
    private String nome;
    public Cliente(String nome) { this.nome = nome; }
    public String getNome() { return nome; }
}

class Livro {
    private String titulo, autor;
    private double preco;
    private int estoque;

    public Livro(String titulo, String autor, double preco, int estoque) {
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public double getPreco() { return preco; }
    public int getEstoque() { return estoque; }
    public void diminuirEstoque(int q) { if (q <= estoque) estoque -= q; }
}

class EstoqueService {
    public void listar(List<Livro> livros) {
        livros.forEach(l -> System.out.println(l.getTitulo() + " | Estoque: " + l.getEstoque()));
    }
}

class VendaService {
    public void vender(Cliente c, Livro l, int q) {
        if (l.getEstoque() < q) {
            System.out.println("Estoque insuficiente de " + l.getTitulo());
            return;
        }
        l.diminuirEstoque(q);
        double total = l.getPreco() * q;
        System.out.println(c.getNome() + " comprou " + q + "x " + l.getTitulo() + " | Total: R$" + total);
    }
}

public class Livraria {
    public static void main(String[] args) {
        Autor a = new Autor("J.K. Rowling");
        Livro l1 = new Livro("Harry Potter 1", a.getNome(), 50, 10);
        Livro l2 = new Livro("Harry Potter 2", a.getNome(), 60, 5);
        Cliente c = new Cliente("Gustavo");

        List<Livro> livros = Arrays.asList(l1, l2);
        EstoqueService est = new EstoqueService();
        VendaService ven = new VendaService();

        est.listar(livros);
        ven.vender(c, l1, 2);
        est.listar(livros);
    }
}
