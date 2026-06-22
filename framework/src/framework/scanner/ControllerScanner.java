package framework.scanner;

import framework.annotation.Controller;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ControllerScanner {

    private static final Logger LOGGER = Logger.getLogger(ControllerScanner.class.getName());

    public static List<Class<?>> scan(String classesPath, String controllerPackages) {
        if (classesPath == null || classesPath.isBlank()) {
            throw new IllegalArgumentException("classesPath must not be null or blank");
        }
        if (controllerPackages == null || controllerPackages.isBlank()) {
            throw new IllegalArgumentException("controllerPackages must not be null or blank");
        }

        File root = new File(classesPath);
        if (!root.isDirectory()) {
            throw new IllegalArgumentException(
                "classesPath does not exist or is not a directory: " + classesPath);
        }

        List<Class<?>> controllers = new ArrayList<>();
        String[] packages = controllerPackages.split("[,;\\s]+");

        scanDirectory(root, root, packages, controllers);
        return controllers;
    }

    private static void scanDirectory(File root, File current, String[] packages, List<Class<?>> controllers) {
        File[] files = current.listFiles();
        if (files == null) {
            LOGGER.warning("Cannot list files in directory: " + current.getAbsolutePath()
                + " (permission denied or I/O error)");
            return;
        }

        for (File file : files) {
            if (file.isDirectory()) {
                scanDirectory(root, file, packages, controllers);
            } else if (file.getName().endsWith(".class")) {
                String className = file.getAbsolutePath()
                        .replace(root.getAbsolutePath() + File.separator, "")
                        .replace(File.separator, ".")
                        .replace(".class", "");
                try {
                    Class<?> clazz = Class.forName(className);
                    boolean startsWithPackage = false;
                    for (String pkg : packages) {
                        if (clazz.getName().startsWith(pkg.trim())) {
                            startsWithPackage = true;
                            break;
                        }
                    }
                    if (startsWithPackage && clazz.isAnnotationPresent(Controller.class)) {
                        controllers.add(clazz);
                    }
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(
                        "Failed to load class '" + className + "' from " + file.getAbsolutePath(), e);
                } catch (LinkageError e) {
                    LOGGER.log(Level.SEVERE,
                        "Linkage error loading class '" + className + "': " + e.getMessage(), e);
                }
            }
        }
    }
}