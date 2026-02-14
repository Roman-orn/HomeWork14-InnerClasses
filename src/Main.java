public class Main {

    static void main(String[] args){

        User user = new User();
        user.print(new User.Message("Lena", "Hello!"));
        user.print(new User.Message("", "How are you!"));
        user.print(new User.Message("Bob", ""));
        user.print(new User.Message(null, null));
    }
}
