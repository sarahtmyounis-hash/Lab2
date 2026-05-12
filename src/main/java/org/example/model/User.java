package org.example.model;

public class  User implements Comparable<User> {

    private String username;
    private String password;

   //we added these for lab3
    private int failedAttempts=0;
    private boolean blocked=false;
    private long blockedAt;

    

    public User(String username, String password) throws Exception {


        //if username length is bigger than 50 throw an exception
        if (username.length() > 50)
            throw new Exception("Username is too long, try something shorter");

        //checking if the username is valid
        if (!isValidUsername(username))
            throw new Exception("Please enter a valid Email as username");


        //checking if the password is valid

        if (password.length() > 12)
            throw new Exception("Your password is too long, try a shorter one");

        if (password.length() < 8)
            throw new Exception("Your password is too short, add more characters");

        if (!isValidPassword(password))
            throw new Exception("Please enter a valid password");


        this.username = username;
        this.password = password;
    }


    //using regex we check if the username is valid
    private boolean isValidUsername(String username) {
        return username.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9][A-Za-z0-9.-]*\\.[A-Za-z]{2,}$");
    }

    private boolean isValidPassword(String password) {
        return password.matches("^(?=.*[A-Za-z])(?=.*\\d)(?=.*[#@!+.,])[A-Za-z\\d#@!+.,]{8,12}$");
    }


    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }


    @Override
    public int compareTo(User other) {
        return this.username.compareTo(other.username);
    }


    @Override
    public String toString() {
        return username + " " + password;
    }



   public void incrementFailedAttempts()
    {
        this.failedAttempts++;
    }
   public void resetFailedAttempts(){
        this.failedAttempts=0;
    }

    public void block()
    {
        this.blocked=true;
    }
    public void unblock()
    {
        this.blocked=false;
    }
    public boolean isBlocked()
    {
        return this.blocked;

    }


    public int getFailedAttempts()
    {
        return this.failedAttempts;
    }
}