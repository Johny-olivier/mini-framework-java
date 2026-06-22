package framework.utils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Stream;

public class FrameworkUtils {

    private static final Logger LOGGER = Logger.getLogger(FrameworkUtils.class.getName());

    // on va getter les fichiers qui ont une anotation (que ce soit @Controller, @Repository, ...) au niveau de la classe ou au niveau des attributs ou au niveau de methodes
    // sur la path (src/ o seulement src/controller, ...)
    public static List<String> getFichiersWhoHas(String annotation, String niveau, String strPath) {
        
        if (strPath == null) {
            strPath = "src/";
        }

        List<String> fichiers = new ArrayList<>();

        Path path = Paths.get(strPath).normalize();

        // Prevent path traversal: reject paths that escape the working directory
        if (path.toString().contains("..")) {
            LOGGER.log(Level.WARNING, "Tentative de traversée de chemin rejetée : {0}", strPath);
            return fichiers;
        }

        try (Stream<Path> stream = Files.walk(path)) {
            stream
                .filter(Files::isRegularFile)
                .filter(pth -> pth.getFileName().toString().toLowerCase().contains(annotation.toLowerCase()))
                .forEach(pth -> fichiers.add(pth.toString()));

        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Erreur lors du parcours du dossier : {0}", e.getMessage());
        }

        return fichiers;
    }
}
