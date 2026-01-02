package fr.univ.paris;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ejb.EJB;
import fr.univ.paris.HelloWorldLocal;  

import java.io.IOException;

@WebServlet("/test-local")  // L'adresse de la page : localhost:8080/HelloWebLocal/test-local
public class TestLocalServlet extends HttpServlet {

    @EJB  
    private HelloWorldLocal helloLocal;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (helloLocal == null) {
            resp.getWriter().println("Erreur : Pas de connexion Local !");
        } else {
            resp.getWriter().println(helloLocal.printHelloWorld());  // Affiche le message
        }
    }
}
