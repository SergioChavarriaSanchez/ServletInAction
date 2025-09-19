package ServletPackage;

import ClassPackage.Procesador;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "FormularioServlet", urlPatterns = {"/FormularioServlet"})
public class FormularioServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        Procesador newUser = null;
        String txtName = request.getParameter("txtName");
        int txtAge = Integer.parseInt(request.getParameter("txtAge"));
        String txtEmail = request.getParameter("txtEmail");
        String msg = "";

        if (txtAge >= 18) {
            msg = "¡El usuario es mayor de edad!";
        } else {
            msg = "¡El usuario es menor de edad!";
        }

        if (!txtName.equals("") && txtAge != 0 && !txtEmail.equals("")) {
            newUser = new Procesador(txtName, txtAge, txtEmail);
        }

        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<style>");
            out.println("body{"
                    + "margin: 0 auto; "
                    + "text-align: center;"
                    + "background: radial-gradient(circle, white 30%, turquoise 100%);"
                    + "font-family: sans-serif;"
                    + "}");
            out.println("</style>");
            out.println("<head>");
            out.println("<title>Servlet FormularioServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Results:</h1>");
            out.println("<p>Un nuevo usuario llamado " + txtName + " a entrado desde " + txtEmail + " "
                    + "y se registra que tiene " + txtAge + " años...</p>");
            out.println(msg);
            out.println("<hr>");
            out.println("<h3>" + newUser.Message() + "</h3>");
            out.println("<img src=\"img.png\" width=\"350\" height=\"350\">");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
