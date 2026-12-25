import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FxDeneme extends Application {
    @Override
    public void start(Stage pencere) {
        Button buton = new Button("Tıkla");
        buton.setOnAction(e -> buton.setText("JavaFX çalışıyor!"));

        VBox kutu = new VBox(buton);
        pencere.setScene(new Scene(kutu, 400, 300));
        pencere.setTitle("Deneme");
        pencere.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}