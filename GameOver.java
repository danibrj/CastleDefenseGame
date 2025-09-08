import javafx.animation.PauseTransition;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class GameOver {

    private final Main stg;  // نگه داشتن رفرنس به Main

    public GameOver(Main stg) {
        this.stg = stg;
    }

    public void show(Stage primaryStage) {
        StackPane root = new StackPane();
        primaryStage.setResizable(false);

        Text gameOverText = new Text("GAME OVER");
        gameOverText.setFont(Font.font("Arial", FontWeight.BOLD, 80));
        gameOverText.setFill(Color.RED);
        root.setStyle("-fx-background-color: black;");
        root.getChildren().add(gameOverText);

        Scene scene = new Scene(root, 800, 600);
        primaryStage.setScene(scene);

        // بعد از 3 ثانیه برگرد منو
        PauseTransition delay = new PauseTransition(Duration.seconds(3));
        delay.setOnFinished(e -> {
//            GameManager.getGins().stopAll();
            stg.getGameManager().stopAll();
            AudioManager.getInstance().stopAll();
            try {
                // دوباره اجرای منو
                stg.start(primaryStage);  // دقیقا مثل بار اولی که برنامه اجرا شد
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        delay.play();
    }

}
