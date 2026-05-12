package org.example;

import org.example.model.User;
import org.example.controller.LoginController;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Scanner;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;


public class UsersApp extends Application {

    //parameters for maximum number of failed attempts, and block time
    private int maxAttempts;
    private int blockTime;







    @Override
    public void start(Stage stage) throws Exception {



        List<String> args = getParameters().getRaw();

        if (args.size() != 2) {
            System.out.println("Usage: n t");
            System.exit(1);
        }

        maxAttempts = Integer.parseInt(args.get(0));
        blockTime = Integer.parseInt(args.get(1));





        //A list to store valid users ( object is email+password)
        ArrayList<User> users = new ArrayList<User>();


        //Create an object that represents a file located at "users.txt"
        File readFile = new File("users.txt");

        //Create a Scanner that reads data from this file
        Scanner reader = new Scanner(readFile);


        //now we are reading the file
        while (reader.hasNextLine()) { //check if there is another line

            String line = reader.nextLine(); //read entire line as a string

            String[] parts = line.trim().split("\\s+"); //split by one or more spaces :
            //parts[0] = username
            //parts[1] = password


            if (parts.length != 2) {  //each line must contain exactly 1 username and 1 password

                System.out.println(line);
                System.out.println("Invalid line format");
                continue;
            }

            //Extract values
            String username = parts[0];
            String password = parts[1];

            //try : create a user object
            try {
                User user = new User(username, password);
                users.add(user);
            } catch (Exception e) {
                System.out.println(line);
                System.out.println(e.getMessage());
            }
        }

        reader.close();



        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/Login.fxml")
        );


        Scene loginScene = new Scene(loader.load(), 600, 400);

        LoginController controller = loader.getController();

        controller.setUsers(users);
        //setting the values of maxAttempts and blocktime for the LoginController
        controller.setLoginSettings(maxAttempts, blockTime);

        stage.setTitle("Login");
        stage.setScene(loginScene);
        stage.show();

        stage.setOnCloseRequest(event -> System.exit(0));
    }


    public static void main(String[] args) {
        launch(args);
    }
}


