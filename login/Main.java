
import java.util.ArrayList;
import java.util.List;

class User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}

interface IUserRepository {
    User findByUsername(String username);
    void addUser(User user);
}

class UserRepository implements IUserRepository {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public User findByUsername(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }
}


class AuthenticationService {

    private IUserRepository userrep;

    public AuthenticationService(IUserRepository userrep){
        this.userrep=userrep;
    }

    public boolean register(String username, String password){

        if(userrep.findByUsername(username)!=null){
            return false;
        }

        userrep.addUser(new User(username, password));
        return true;

    }

    public boolean login(String username, String password) {

        User user = userrep.findByUsername(username);
        if(user==null){
            return false;
        }

        return user.getPassword().equals(password);
    }
}


public class Main {

    public static void main(String[] args) {

        UserRepository repository = new UserRepository();
        AuthenticationService auth =
                new AuthenticationService(repository);

        // Register users
        auth.register("admin", "1234");
        auth.register("maisha", "abcd");

        // Login attempt
        boolean success = auth.login("admin", "1234");

        if (success) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Invalid Username or Password");
        }
    }
}