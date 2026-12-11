public class Libro extends MaterialBiblioteca implements Prestable {
    private String autor;
    private boolean prestado;

    public Libro(String codigo, String titulo, int anioPublicacion, String autor) {
        super(codigo, titulo, anioPublicacion);
        this.autor = autor;
        this.prestado = false;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    @Override
    public String getTipoMaterial() {
        return "Libro";
    }

    @Override
    public boolean prestar() {
        if (prestado) {
            return false;
        }
        prestado = true;
        return true;
    }

    @Override
    public boolean devolver() {
        if (!prestado) {
            return false;
        }
        prestado = false;
        return true;
    }

    @Override
    public boolean estaPrestado() {
        return prestado;
    }

    @Override
    public void mostrarResumen() {
        String estado = prestado ? "Prestado" : "Disponible";
        System.out.printf("Tipo: %-8s | Código: %-10s | Año: %04d | Título: %s | Autor: %s | Estado: %s%n",
                getTipoMaterial(), getCodigo(), getAnioPublicacion(), getTitulo(), autor, estado);
    }
}


