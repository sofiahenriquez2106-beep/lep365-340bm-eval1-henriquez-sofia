public class Revista extends MaterialBiblioteca implements Prestable {

    private String periodicidad;
    private int numeroEdicion;

    public Revista(String codigo, String titulo, int anioPublicacion, String periodicidad, int numeroEdicion) {
        super(codigo, titulo, anioPublicacion);
        this.periodicidad = periodicidad;
        this.numeroEdicion = numeroEdicion;
    }

    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        this.periodicidad = periodicidad;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public String getTipoMaterial() {
        return "Revista";
    }

    @Override
    public boolean prestar() {
        System.out.println("no es prestable");
        return false;
    }

    @Override
    public boolean devolver() {
        System.out.println("no es prestable");
        return false;
    }

    @Override
    public boolean estaPrestado() {
        return false;
    }

    @Override
    public void mostrarResumen() {
        System.out.printf("Tipo: %-8s | Código: %-10s | Año: %04d | Título: %s | Periodicidad: %s | Edición: #%d | Estado: No prestable%n",
                getTipoMaterial(), getCodigo(), getAnioPublicacion(), getTitulo(), periodicidad, numeroEdicion);
    }
}

