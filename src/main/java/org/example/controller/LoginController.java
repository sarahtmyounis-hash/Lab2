package org.example.controller;


import org.example.model.User;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class LoginController {
  //lab3 variables
    private int maxAttempts;
    private int blockTime;


    public void setLoginSettings(int maxAttempts, int blockTime) {
        this.maxAttempts = maxAttempts;
        this.blockTime = blockTime;
    }

    //these are the variables that connect to the FXML
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;


    //Array to store valid users
    private ArrayList<User> users;


    //This receives the users list (valid users from users.txt)
    public void setUsers(ArrayList<User> users) {
        this.users = users;
    }



    //This part runs when the Login button is clicked
    @FXML
    private void onLoginClicked() throws IOException {


        //Reads input
        String username = usernameField.getText();
        String password = passwordField.getText();

      //variable to hold the user object when we find it 
        User foundUser = null;


        for (User user : users) {
            //we will check if the entered username is valid and exists
            if (user.getUsername().equals(username))
            {
                foundUser = user;
                break;
            }

            }

     //Username is incorrect , does not exist
        if (foundUser == null) {
            errorLabel.setText("Username does not exist");
            return;
        }

        //Make a final reference for the thread
        final User currentUser = foundUser;

       //if we found a correct email but the password does not match (meaning user input for password is incorrect
        if (!currentUser.getPassword().equals(password)) {

            Thread failedAttemptThread = new Thread(() -> {

                //increase failed attempts
                currentUser.incrementFailedAttempts();


                //check if user should be blocked
                if (currentUser.getFailedAttempts() >= maxAttempts) {

                    //number of max attempts has been exceeded , block this user
                    currentUser.block();

                    //This updates the JavaFX label safely from inside the thread
                    Platform.runLater(() -> {
                        errorLabel.setText("User blocked");
                    });


                    //the user has been blocked , start the countdown for blocking time
                    Thread unblockThread = new Thread(() -> {
                        try {
                            Thread.sleep(blockTime * 1000L);

                            currentUser.unblock();
                            currentUser.resetFailedAttempts();

                            Platform.runLater(() -> {
                                errorLabel.setText("User is no longer blocked. Try again.");
                            });

                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    });

                    unblockThread.start();






                    //if  the password is wrong but the user still has attempts left
                } else {

                    Platform.runLater(() -> {
                        errorLabel.setText("Wrong password");
                    });
                }

            });

            //run the thread
            failedAttemptThread.start();

            return;
        }


        //if the password has been entered correctly
       else {

            Thread blockedCheckThread = new Thread(() -> {

                if (currentUser.isBlocked()) {

                    Platform.runLater(() -> {
                        errorLabel.setText("User is blocked");
                    });

                } else {

                    Platform.runLater(() -> {
                        try {
                            openWelcomePage();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    });

                }

            });

            blockedCheckThread.start();

        }
        
    }

    private void openWelcomePage() throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/welcome.fxml")
        );

        Scene welcomeScene = new Scene(loader.load(), 400, 300);

        Stage stage = (Stage) usernameField.getScene().getWindow();

        stage.setScene(welcomeScene);
        stage.setTitle("Welcome");
    }
}