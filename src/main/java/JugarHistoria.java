import com.google.gson.Gson;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

//
// Clase principal para jugar la historia
public class JugarHistoria {
    public static void main(String[] args) {
        Gson gson = new Gson();
        HistoriaData historiaData = null;

        try {
            FileReader reader = new FileReader("historia.json");
            historiaData = gson.fromJson(reader, HistoriaData.class);
            reader.close();
        } catch (IOException e) {
            System.out.println("Error al leer el archivo JSON: " + e.getMessage());
            return;
        }

        if (historiaData != null) {
            List<Capitulo> capitulos = historiaData.getHistoria().getCapitulos();
            Scanner scanner = new Scanner(System.in);
            int idActual = 1;

            while (idActual != 0) {
                int finalIdActual = idActual;
                Optional<Capitulo> capituloActual = capitulos.stream()
                        .filter(c -> c.getId() == finalIdActual)
                        .findFirst();

                if (capituloActual.isPresent()) {
                    Capitulo capitulo = capituloActual.get();
                    System.out.println("--- " + capitulo.getTitulo() + " ---");
                    System.out.println(capitulo.getTexto());
                    System.out.println("-------------------------------------");

                    List<Opcion> opciones = capitulo.getOpciones();
                    if (opciones != null && !opciones.isEmpty()) {
                        System.out.println("Elige tu próxima acción:");
                        for (int i = 0; i < opciones.size(); i++) {
                            System.out.println((i + 1) + ". " + opciones.get(i).getTexto());
                        }

                        if (scanner.hasNextInt()) {
                            int opcionElegida = scanner.nextInt();
                            if (opcionElegida > 0 && opcionElegida <= opciones.size()) {
                                idActual = opciones.get(opcionElegida - 1).getSiguienteId();
                            } else {
                                System.out.println("Opción inválida. Saliendo del juego.");
                                idActual = 0;
                            }
                        } else {
                            System.out.println("Entrada no válida. Saliendo del juego.");
                            idActual = 0;
                        }
                    } else {
                        System.out.println("Fin de la historia. ¡Gracias por jugar!");
                        idActual = 0;
                    }
                } else {
                    System.out.println("Fin de la historia o ID de capítulo inválido. Saliendo del juego.");
                    idActual = 0;
                }
            }
            scanner.close();
        }
    }
}