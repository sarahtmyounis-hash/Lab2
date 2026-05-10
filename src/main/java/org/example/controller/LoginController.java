package org.example.controller;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.model.User;
import org.example.model.User;

import java.io.IOException;
import java.util.ArrayList;

public class LoginController {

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

        for (User user : users) {
            if (user.getUsername().equals(username)
                    && user.getPassword().equals(password)) {

                openWelcomePage();
                return;
            }
        }

        errorLabel.setText("Username or password do not match");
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