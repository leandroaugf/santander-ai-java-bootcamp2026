import dao.ClientDAO;
import dao.GenericDAO;
import dao.UserDAO;
import domain.ClientDomain;
import domain.UserDomain;
import domain.GenericDomain;

public class MainGenerics {

    private static final GenericDAO<Integer, UserDomain> userDAO = new UserDAO();
    private static final GenericDAO<String, ClientDomain> clientDAO = new ClientDAO();

    public static void main(String[] args) {
        var user = new UserDomain(1, "João", 36);

        System.out.println("===== userDAO begins =====");
        System.out.println(userDAO.count());
        System.out.println(userDAO.save(1, user));
        System.out.println(userDAO.findAll());
        System.out.println(userDAO.count());

        System.out.println(userDAO.delete(new UserDomain(-1, "", -1)));
        System.out.println(userDAO.delete(user));
        System.out.println(userDAO.findAll());
        System.out.println("===== userDAO ends =====");

        System.out.println();
        var client = new ClientDomain("2", "Leandro", 23);

        // pt2
        System.out.println("===== clientDAO begins =====");
        System.out.println(clientDAO.count());
        System.out.println(clientDAO.save(1, client));
        System.out.println(clientDAO.findAll());
        System.out.println(clientDAO.count());

        System.out.println(clientDAO.delete(new ClientDomain("-1", "", -1)));
        System.out.println(clientDAO.delete(client));
        System.out.println(clientDAO.findAll());
        System.out.println("===== clientDAO ends =====");


    }
}
