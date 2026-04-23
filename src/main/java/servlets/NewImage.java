package servlets;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import HTTPeXist.HTTPeXist;

public class NewImage extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private HTTPeXist eXist;

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        System.out.println("---> Entrando en init() de NewImage");
        eXist = new HTTPeXist("http://localhost:8080");
        System.out.println("---> Saliendo de init() de NewImage");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("---> Entrando en doGet() de NewImage");

        String nombre = request.getParameter("nombre");
        String collection = request.getParameter("collection");

        String svg = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"200\" height=\"200\"></svg>";

        int status = eXist.subirString(collection, svg, nombre + ".svg");
        System.out.println("STATUS NEW IMAGE: " + status);

        if (status == 201 || status == 200) {
            response.sendRedirect("apiLR?collection=" + collection);
        } else {
            request.setAttribute("informacion", "No se ha podido crear la imagen");
            RequestDispatcher rd = request.getRequestDispatcher("/jsp/index.jsp");
            rd.forward(request, response);
        }

        System.out.println("<--- Saliendo de doGet() de NewImage");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}