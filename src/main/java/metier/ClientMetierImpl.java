package metier;

import java.util.List;
import dao.IClientDao;
import entities.Client;

public class ClientMetierImpl implements IClientMetier {
    private IClientDao dao;

    public void setDao(IClientDao dao) { this.dao = dao; }

    @Override
    public void addClient(Client c) { dao.addClient(c); }

    @Override
    public void deleteClient(int id) { dao.deleteClient(id); }

    @Override
    public Client getClient(int id) { return dao.getClient(id); }

    @Override
    public List<Client> getClients() { return dao.getAllClients(); }

    @Override
    public List<Client> chercherClients(String motCle) { return dao.chercherClients(motCle); }

    @Override
    public void updateClient(Client c) { dao.updateClient(c); }
}
