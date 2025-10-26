package metier;

import java.util.List;
import entities.Client;

public interface IClientMetier {
    void addClient(Client c);
    void deleteClient(int id);
    Client getClient(int id);
    List<Client> getClients();
    List<Client> chercherClients(String motCle);
    void updateClient(Client c);
}