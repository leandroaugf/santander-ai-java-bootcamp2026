import domain.User;
import domain.Contact;
import domain.ContactType;

import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

import static domain.Sex.MALE;
import static domain.Sex.FEMALE;
import static domain.ContactType.*;

public class MainStream {

    public static void main(String[] args) {
        List<User> users = new ArrayList<>(generateUsers());

        var values = users.stream()
                .flatMap(u -> u.contacts().stream())
                .filter(c -> c.type() == PHONE)
                .sorted(Comparator.comparing(Contact::description))
                    .toList();

        values.forEach(System.out::println);
        System.out.println("====================");

        var values2 = users.stream()
                .flatMap(u -> u.contacts().stream())
                .filter(c -> c.type() == PHONE)
                .map(c-> c.description().replace("(", "")
                        .replace(")", "")
                        .replace("-", ""));

        values2.forEach(System.out::println);
    }

    private static List<User> generateUsers() {

        var contact1 = List.of(
                new Contact("(11)11111-1111", ContactType.PHONE),
                new Contact("leandro@gmail.com", EMAIL)
        );
        var contact2 = List.of( // SÓ CELULAR
                new Contact("(21)92111-1111", ContactType.PHONE)
        );
        var contact3 = List.of(
                new Contact("(31)99876-5432", ContactType.PHONE),
                new Contact("carlao@gmail.com", EMAIL)
        );
        var contact4 = List.of( // SÓ EMAIL
                new Contact("duda@gmail.com", EMAIL)
        );
        var contact5 = List.of(
                new Contact("(81)8888-0090", ContactType.PHONE),
                new Contact("(81)99090-4000", ContactType.PHONE)
        );

        var user1 = new User("Leandro", 23, MALE, new ArrayList<>(contact1));
        var user2 = new User("Maria", 30, FEMALE, new ArrayList<>(contact2));
        var user3 = new User("Carlos", 35, MALE, new ArrayList<>(contact3));
        var user4 = new User("Eduarda", 50, FEMALE, new ArrayList<>(contact4));
        var user5 = new User("Glenda", 41, FEMALE, new ArrayList<>(contact5));
        var user6 = new User("Bruna", 18, FEMALE, new ArrayList<>());

        return List.of(user1, user2, user3, user4, user5, user6);
    }
}
