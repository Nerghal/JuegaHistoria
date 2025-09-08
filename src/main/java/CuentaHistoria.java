import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CuentaHistoria {
    public static void main(String[] args) {
        // Objeto para leer y escribir JSON de forma "bonita"
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        HistoriaData historiaData = null;

        try {
            // 1. Leer el archivo JSON existente
            FileReader reader = new FileReader("historia.json");
            historiaData = gson.fromJson(reader, HistoriaData.class);
            reader.close();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo JSON: " + e.getMessage());
        }

        if (historiaData != null) {
            // 2. Obtener la lista de capítulos para trabajar con ella
            List<Capitulo> capitulos = historiaData.getHistoria().getCapitulos();

            // 3. Obtener el ID para el nuevo capítulo
            int idNuevoCapitulo = capitulos.size() + 1;

            // 4. Crear el nuevo objeto Capitulo
            Capitulo nuevoCapitulo = new Capitulo(idNuevoCapitulo, "El siguiente paso", "El héroe descubrió que el código no era tan difícil como parecía.");

            // 5. Añadir el nuevo capítulo a la lista
            capitulos.add(nuevoCapitulo);

            try {
                // 6. Escribir la historia completa de nuevo en el archivo JSON
                FileWriter writer = new FileWriter("historia.json");
                gson.toJson(historiaData, writer);
                writer.close();
                System.out.println("¡Capítulo añadido exitosamente!");

            } catch (IOException e) {
                System.out.println("Error al escribir en el archivo JSON: " + e.getMessage());
            }
        }
    }
}