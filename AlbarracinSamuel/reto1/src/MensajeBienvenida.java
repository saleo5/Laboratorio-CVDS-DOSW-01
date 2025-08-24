import java.util.List;
import java.util.stream.Collectors;

public class MensajeBienvenida {

    public static String generarMensaje(List<Estudiante> estudiantes) {
        // Generamos la descripción de cada estudiante
        String descripcion = estudiantes.stream()
                .map(e -> e.getNombre() + " estudiante de la escuela de "
                        + e.getSemestre() + " semestre de "
                        + e.getEdad() + " años")
                .collect(Collectors.joining(" y "));

        // Generamos la lista de correos
        String correos = estudiantes.stream()
                .map(Estudiante::getCorreo)
                .collect(Collectors.joining(" y "));

        return "¡Hola Bienvenidos! este es el grupo conformado por "
                + descripcion + ", mi correo institucionales es "
                + correos;
    }
}
