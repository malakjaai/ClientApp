package dao;

import java.util.List;
import entities.Client;

public interface IClientDao {
    void addClient(Client c);
    void deleteClient(int id);
    Client getClient(int id);
    List<Client> getAllClients();
    List<Client> chercherClients(String motCle);
    void updateClient(Client c);
}