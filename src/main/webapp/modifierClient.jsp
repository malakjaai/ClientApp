<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="metier.IClientMetier, metier.ClientMetierImpl, dao.ClientDaoImpl, entities.Client" %>
<%
    int id = Integer.parseInt(request.getParameter("id"));
    IClientMetier metier = new ClientMetierImpl();
    ((ClientMetierImpl) metier).setDao(new ClientDaoImpl());
    Client c = metier.getClient(id);
%>
<html>
<head>
    <title>Modifier Client</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="p-4">
<h2>Modifier Client</h2>
<form method="post" action="ClientServlet">
    <input type="hidden" name="id" value="<%= c.getId() %>">
    <div class="mb-3">
        <label>Nom</label>
        <input type="text" name="nom" value="<%= c.getNom() %>" class="form-control" required>
    </div>
    <div class="mb-3">
        <label>Prénom</label>
        <input type="text" name="prenom" value="<%= c.getPrenom() %>" class="form-control" required>
    </div>
    <div class="mb-3">
        <label>Âge</label>
        <input type="number" name="age" value="<%= c.getAge() %>" class="form-control" required>
    </div>
    <button type="submit" class="btn btn-primary">Modifier</button>
    <a href="ClientServlet" class="btn btn-secondary">Annuler</a>
</form>
</body>
</html>