package dao;

import java.sql.*;
import java.util.*;
import entities.Client;

public class ClientDaoImpl implements IClientDao {
    private Connection connection = SingletonConnection.getConnection();

    @Override
    public void addClient(Client c) {
        try {
            PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO clients(nom, prenom, age) VALUES (?, ?, ?)");
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setInt(3, c.getAge());
            ps.executeUpdate();
            ps.close();
        } catch(Exception e) { e.printStackTrace(); }
    }

    @Override
    public void deleteClient(int id) {
        try {
            PreparedStatement ps = connection.prepareStatement(
                "DELETE FROM clients WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
        } catch(Exception e) { e.printStackTrace(); }
    }

    @Override
    public Client getClient(int id) {
        Client c = null;
        try {
            PreparedStatement ps = connection.prepareStatement(
                "SELECT * FROM clients WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) c = new Client(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"), rs.getInt("age"));
            rs.close(); ps.close();
        } catch(Exception e) { e.printStackTrace(); }
        return c;
    }

    @Override
    public List<Client> getAllClients() {
        List<Client> clients = new ArrayList<>();
        try {
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM clients");
            while(rs.next()) clients.add(new Client(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"), rs.getInt("age")));
            rs.close(); st.close();
        } catch(Exception e) { e.printStackTrace(); }
        return clients;
    }

    @Override
    public List<Client> chercherClients(String motCle) {
        List<Client> clients = new ArrayList<>();
        try {
            PreparedStatement ps = connection.prepareStatement(
                "SELECT * FROM clients WHERE nom LIKE ? OR prenom LIKE ?");
            ps.setString(1, "%" + motCle + "%");
            ps.setString(2, "%" + motCle + "%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()) clients.add(new Client(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"), rs.getInt("age")));
            rs.close(); ps.close();
        } catch(Exception e) { e.printStackTrace(); }
        return clients;
    }

    @Override
    public void updateClient(Client c) {
        try {
            PreparedStatement ps = connection.prepareStatement(
                "UPDATE clients SET nom=?, prenom=?, age=? WHERE id=?");
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setInt(3, c.getAge());
            ps.setInt(4, c.getId());
            ps.executeUpdate();
            ps.close();
        } catch(Exception e) { e.printStackTrace(); }
    }
}