import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.Scene;

public class LoginScreen {

    private VBox view;
    private static final String BACKGROUND_STYLE = "-fx-background-color: linear-gradient(to bottom right, #f8d7da, #d1ecf1);";

    public LoginScreen(Stage stage) {
        TextField username = new TextField();
        username.setPromptText("Username");
        username.setStyle("-fx-background-color: #ffffff; -fx-border-color: #f5c6cb; -fx-border-radius: 5; -fx-padding: 8;");
        username.setMaxWidth(200);

        PasswordField password = new PasswordField();
        password.setPromptText("Password");
        password.setStyle("-fx-background-color: #ffffff; -fx-border-color: #f5c6cb; -fx-border-radius: 5; -fx-padding: 8;");
        password.setMaxWidth(200);

        Label message = new Label();
        message.setTextFill(Color.RED);

        Button loginBtn = new Button("Login");
        loginBtn.setStyle("-fx-background-color: #f5c6cb; -fx-text-fill: #721c24; -fx-font-weight: bold; -fx-padding: 10 20; -fx-border-radius: 5; -fx-background-radius: 5;");
        loginBtn.setOnMouseEntered(e -> loginBtn.setStyle("-fx-background-color: #f1b0b7; -fx-text-fill: #721c24; -fx-font-weight: bold; -fx-padding: 10 20; -fx-border-radius: 5; -fx-background-radius: 5;"));
        loginBtn.setOnMouseExited(e -> loginBtn.setStyle("-fx-background-color: #f5c6cb; -fx-text-fill: #721c24; -fx-font-weight: bold; -fx-padding: 10 20; -fx-border-radius: 5; -fx-background-radius: 5;"));

        loginBtn.setOnAction(e -> {
            if (username.getText().equals("Lera") && password.getText().equals("1234")) {
                PlannerScreen planner = new PlannerScreen();
                Scene plannerScene = new Scene(planner.getView(), 1000, 700);
                stage.setScene(plannerScene);
            } else {
                message.setText("Incorrect username or password.");
            }
        });

        view = new VBox(15, username, password, loginBtn, message);
        view.setPadding(new Insets(30));
        view.setAlignment(Pos.CENTER);
        view.setStyle(BACKGROUND_STYLE);
    }

    public Parent getView() {
        return view;
    }
}