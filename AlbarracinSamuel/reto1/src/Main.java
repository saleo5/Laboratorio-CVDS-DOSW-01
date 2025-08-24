import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Estudiante> estudiantes = Arrays.asList(
                new Estudiante("Samuel Albarracin", 21, "samuel.albarracin-v@mail.escuelaing.edu.co", 6)
        );
        String mensaje = MensajeBienvenida.generarMensaje(estudiantes);
        System.out.println(mensaje);
    }
}
