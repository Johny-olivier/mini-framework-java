package framework.utils;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class FrameworkUtils {
    // on va getter les fichiers qui ont une anotation (que ce soit @Controller, @Repository, ...) au niveau de la classe ou au niveau des attributs ou au niveau de methodes
    // sur la path (src/ o seulement src/controller, ...)
    public static List<String> getFichiersWhoHas(String annotation, String niveau, String strPath) {
        if (annotation == null || annotation.isBlank()) {
            throw new IllegalArgumentException("annotation must not be null or blank");
        }

        if (strPath == null) {
            strPath = "src/";
        }

        Path path = Paths.get(strPath);
        if (!Files.isDirectory(path)) {
            throw new IllegalArgumentException(
                "Path does not exist or is not a directory: " + path.toAbsolutePath());
        }

        List<String> fichiers = new ArrayList<>();

        try (Stream<Path> stream = Files.walk(path)) {
            stream
                .filter(Files::isRegularFile)
                .filter(pth -> pth.getFileName().toString().toLowerCase().contains(annotation.toLowerCase()))
                .forEach(pth -> fichiers.add(pth.toString()));
        } catch (IOException e) {
            throw new UncheckedIOException(
                "Error walking directory '" + path.toAbsolutePath() + "'", e);
        }

        return fichiers;
    }
}
