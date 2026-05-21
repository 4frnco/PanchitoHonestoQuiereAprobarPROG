import java.util.ArrayList;

public class Biblioteca {
    private final String nome;
    private ArrayList<Libro> catalogo;

    public Biblioteca(String nome) {
        this.nome = nome;
        this.catalogo = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Libro> getCatalogo() {
        return catalogo;
    }

    public boolean addLibro(Libro l) {
        for (Libro libro : catalogo) {
            if (libro.getIsbn().equals(l.getIsbn())) {
                return false;
            }
        }
        catalogo.add(l);
        return true;
    }

    public ArrayList<Libro> buscarPorAutor(String autor) {
        ArrayList<Libro> resultados = new ArrayList<>();
        for (Libro libro : catalogo) {
            if (libro.getAutor().equalsIgnoreCase(autor)) {
                resultados.add(libro);
            }
        }
        return resultados;
    }

    public void prestarLibro(String isbn) throws LibroPrestadoException {
        Libro libroAtopado = null;
        for (Libro libro : catalogo) {
            if (libro.getIsbn().equals(isbn)) {
                libroAtopado = libro;
                break;
            }
        }

        if (libroAtopado == null) {
            throw new IllegalArgumentException("O libro co ISBN indicado non existe.");
        }

        if (!libroAtopado.isDisponible()) {
            throw new LibroPrestadoException("O libro xa está prestado.");
        }

        libroAtopado.setDisponible(false);
    }
}