public abstract class MaterialBiblioteca {
    private String codigo;
    private String titulo;
    private int anioPublicacion;

    public MaterialBiblioteca(String codigo, String titulo, int anioPublicacion) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
    }

    public String getCodigo(){
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public abstract String getTipoMaterial();

    public void mostrarResumen() {
        System.out.printf("Tipo: %-8s | Código: %-10s | Año: %04d | Título: %s%n",
                getTipoMaterial(), codigo, anioPublicacion, titulo);
    }
}


