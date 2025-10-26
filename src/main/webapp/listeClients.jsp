<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="entities.Client" %>
<html>
<head>
    <title>Liste des Clients</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="p-4">
<h2>Liste des Clients</h2>

<form method="get" action="ClientServlet" class="mb-3">
    <input type="text" name="motCle" placeholder="Recherche par nom ou prénom" class="form-control w-25 d-inline">
    <button type="submit" class="btn btn-primary">Rechercher</button>
    <a href="ClientServlet" class="btn btn-secondary">Tout afficher</a>
</form>

<a href="ajouterClient.jsp" class="btn btn-success mb-3">Ajouter un Client</a>

<table class="table table-bordered">
    <thead>
        <tr>
            <th>ID</th>
            <th>Nom</th>
            <th>Prénom</th>
            <th>Âge</th>
            <th>Actions</th>
        </tr>
    </thead>
    <tbody>
    <%
        List<Client> clients = (List<Client>) request.getAttribute("clients");
        if (clients != null) {
            for (Client c : clients) {
    %>
        <tr>
            <td><%= c.getId() %></td>
            <td><%= c.getNom() %></td>
            <td><%= c.getPrenom() %></td>
            <td><%= c.getAge() %></td>
            <td>
                <a href="modifierClient.jsp?id=<%= c.getId() %>" class="btn btn-warning btn-sm">Modifier</a>
                <a href="ClientServlet?action=supprimer&id=<%= c.getId() %>" class="btn btn-danger btn-sm"
                   onclick="return confirm('Supprimer ce client ?')">Supprimer</a>
            </td>
        </tr>
    <%
            }
        }
    %>
    </tbody>
</table>
</body>
</html>
