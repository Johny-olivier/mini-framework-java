package framework.servlet;

import framework.scanner.ControllerScanner;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class FrontControllerServlet extends HttpServlet {

    private List<Class<?>> controllers;

    @Override
    public void init() throws ServletException {
        String classesPath = getServletContext().getRealPath("/WEB-INF/classes");
        if (classesPath == null || classesPath.isBlank()) {
            throw new ServletException(
                "Cannot resolve '/WEB-INF/classes'. Ensure the application is deployed as an exploded WAR.");
        }

        String controllerPackage = getServletConfig().getInitParameter("controller-package");
        if (controllerPackage == null || controllerPackage.isBlank()) {
            throw new ServletException(
                "Missing required init-param 'controller-package' in web.xml.");
        }

        try {
            controllers = ControllerScanner.scan(classesPath, controllerPackage);
        } catch (Exception e) {
            throw new ServletException("Failed to scan controllers", e);
        }

        if (controllers.isEmpty()) {
            getServletContext().log(
                "WARNING: No controllers found in package(s) '" + controllerPackage
                + "' under path '" + classesPath + "'.");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        processController(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        processController(request, response);
    }

    private void processController(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/plain;charset=UTF-8");
        var writer = response.getWriter();
        writer.println("URL : " + request.getRequestURI());
        writer.println("Méthode : " + request.getMethod());
        writer.println("Controllers : " + controllers.toString());
    }
}