package whoami.boyinjeju.application.user;

public record SignUpCommand(String email, String password, String name) {

    @Override
    public String toString() {
        return "SignUpCommand[password=****]";
    }
}
