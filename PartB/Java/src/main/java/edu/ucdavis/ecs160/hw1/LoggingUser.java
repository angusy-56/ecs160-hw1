package edu.ucdavis.ecs160.hw1;

public class LoggingUser implements User {
    private User user;

    public LoggingUser(User user) {
        this.user = user;
    }

    @Override
    public String getName() {
        System.out.println("[LOG] " + user.getClass().getSimpleName() + ".getName()");
        return user.getName();
    }

    @Override
    public String getEmail() {
        System.out.println("[LOG] " + user.getClass().getSimpleName() + ".getEmail()");
        return user.getEmail();
    }

    @Override
    public void setEmail(String email) {
        System.out.println("[LOG] " + user.getClass().getSimpleName() + ".setEmail(\"" + email + "\")");
        user.setEmail(email);
    }
}
