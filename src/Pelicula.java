public class Pelicula {
    private String titulo;
    private String director;
    private int duracionMinutos;

    public Pelicula(String titulo, String director, int duracionMinutos) {
        setTitulo(titulo);
        setDirector(director);
        setDuracionMinutos(duracionMinutos);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede ser nulo ni estar vacío.");
        }
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        if (director == null || director.trim().isEmpty()) {
            throw new IllegalArgumentException("El director no puede ser nulo ni estar vacío.");
        }
        this.director = director;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        if (duracionMinutos <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor que 0 minutos.");
        }
        this.duracionMinutos = duracionMinutos;
    }

    public void mostrarInformacion() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "Película: " + titulo + " | Director: " + director + " | Duración: " + duracionMinutos + " min";
    }
}
