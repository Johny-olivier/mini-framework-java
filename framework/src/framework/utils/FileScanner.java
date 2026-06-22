package framework.utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

/**
 * Shared utility for recursive file discovery, used by both
 * ControllerScanner (scanning .class files) and FrameworkUtils
 * (scanning source files).
 */
public class FileScanner {

    public static List<File> walkFiles(File root, Predicate<File> filter) {
        List<File> result = new ArrayList<>();
        collectFiles(root, filter, result);
        return result;
    }

    public static List<Path> walkPaths(Path root, Predicate<Path> filter) {
        List<Path> result = new ArrayList<>();
        try (Stream<Path> stream = Files.walk(root)) {
            stream
                .filter(Files::isRegularFile)
                .filter(filter)
                .forEach(result::add);
        } catch (Exception e) {
            System.err.println("Erreur lors du parcours du dossier : " + e.getMessage());
        }
        return result;
    }

    public static String resolveClassName(File classFile, File root) {
        return classFile.getAbsolutePath()
                .replace(root.getAbsolutePath() + File.separator, "")
                .replace(File.separator, ".")
                .replace(".class", "");
    }

    public static boolean matchesAnyPackage(String className, String[] packages) {
        for (String pkg : packages) {
            if (className.startsWith(pkg.trim())) {
                return true;
            }
        }
        return false;
    }

    private static void collectFiles(File dir, Predicate<File> filter, List<File> result) {
        File[] files = dir.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory()) {
                collectFiles(file, filter, result);
            } else if (filter.test(file)) {
                result.add(file);
            }
        }
    }
}
