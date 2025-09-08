import java.util.List;

public class Capitulo {
    private int id;
    private String titulo;
    private String texto;
    private List<Opcion> opciones;

    // Constuctor vacio
    public Capitulo() {
    }

    // Constructor con parametros

    public Capitulo(int id, String titulo, String texto) {
        this.id = id;
        this.titulo = titulo;
        this.texto = texto;
    }


    // Getters y setters


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public List<Opcion> getOpciones() {
        return opciones;
    }
}
