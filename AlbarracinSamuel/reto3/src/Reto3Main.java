import java.util.function.Function;

public class Reto3Main {
    public static void main(String[] args) {
        String mensaje = "Hola";
        Function<String, String> builderLambda = EcoBuilder::ecoTresVeces;
        System.out.println("EcoBuilder: " + builderLambda.apply(mensaje));
        Function<String, String> bufferLambda = EcoBuffer::ecoInvertido;
        System.out.println("EcoBuffer: " + bufferLambda.apply(mensaje));
        Function<String, String> fusionLambda = EcoFusion::ecoFusionado;
        System.out.println("EcoFusion: " + fusionLambda.apply(mensaje));
    }
}
