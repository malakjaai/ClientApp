package presentation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import metier.ClientMetierImpl;
import metier.IClientMetier;
import dao.ClientDaoImpl;
import entities.Client;

import java.io.IOException;
import java.util.List;

@WebServlet("/ClientServlet")
public class ClientServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private IClientMetier metier;

    @Override
    public void init() throws ServletException {
        metier = new ClientMetierImpl();
        ((ClientMetierImpl) metier).setDao(new ClientDaoImpl());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("supprimer".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            metier.deleteClient(id);
            response.sendRedirect("ClientServlet");
            return;
        }

        String motCle = request.getParameter("motCle");
        List<Client> clients;
        if (motCle != null && !motCle.isEmpty()) {
            clients = metier.chercherClients(motCle);
        } else {
            clients = metier.getClients();
        }

        request.setAttribute("clients", clients);
        request.getRequestDispatcher("listeClients.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String idStr = request.getParameter("id");
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        int age = Integer.parseInt(request.getParameter("age"));

        Client c = new Client();
        c.setNom(nom);
        c.setPrenom(prenom);
        c.setAge(age);

        if (idStr == null || idStr.isEmpty()) {
            metier.addClient(c);
        } else {
            c.setId(Integer.parseInt(idStr));
            metier.updateClient(c);
        }
        response.sendRedirect("ClientServlet");
    }
}