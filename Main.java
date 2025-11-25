import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        LoginScreen login = new LoginScreen(stage);
        Scene scene = new Scene(login.getView(), 400, 250);

        stage.setTitle("Planner App - Login");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}