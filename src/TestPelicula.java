public class TestPelicula {
    public static void main(String[] args) {
        // 1. Crear película válida y mostrarla
        Pelicula p1 = new Pelicula("Inception", "Christopher Nolan", 148);
        p1.mostrarInformacion();

        // 2. Modificar sus atributos con valores válidos
        p1.setTitulo("Interstellar");
        p1.setDuracionMinutos(169);
        System.out.println("Después de modificar -> " + p1);

        // 3. Probar valores inválidos capturando las excepciones
        try {
            p1.setDuracionMinutos(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }

        try {
            p1.setTitulo("");
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
    }
}
