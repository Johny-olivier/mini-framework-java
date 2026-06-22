package framework.utils;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class FrameworkUtils {

    public static List<String> getFichiersWhoHas(String annotation, String niveau, String strPath) {
        if (strPath == null) {
            strPath = "src/";
        }

        Path path = Paths.get(strPath);

        List<Path> matched = FileScanner.walkPaths(path,
                pth -> pth.getFileName().toString().toLowerCase().contains(annotation.toLowerCase()));

        return matched.stream()
                .map(Path::toString)
                .collect(Collectors.toList());
    }
}
