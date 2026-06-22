package framework.scanner;

import framework.annotation.Controller;
import framework.utils.FileScanner;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ControllerScanner {

    public static List<Class<?>> scan(String classesPath, String controllerPackages) {
        List<Class<?>> controllers = new ArrayList<>();
        File root = new File(classesPath);

        String[] packages = controllerPackages.split("[,;\\s]+");

        List<File> classFiles = FileScanner.walkFiles(root, f -> f.getName().endsWith(".class"));

        for (File classFile : classFiles) {
            try {
                String className = FileScanner.resolveClassName(classFile, root);
                Class<?> clazz = Class.forName(className);

                if (FileScanner.matchesAnyPackage(clazz.getName(), packages)
                        && clazz.isAnnotationPresent(Controller.class)) {
                    controllers.add(clazz);
                }
            } catch (Exception e) {
                System.err.println("Impossible de charger : " + classFile.getName());
                e.printStackTrace();
            }
        }

        return controllers;
    }
}
