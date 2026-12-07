import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class mp3player extends Application {
    
    public void start(Stage primaryStage) {
        // Specify the audio file path
        String path = "/home/jaredc/prog_2_fall/mp3player/Greater.mp3";
        Media sound = new Media(path);
        MediaPlayer mediaPlayer = new MediaPlayer(sound);

        // Play the audio
        mediaPlayer.play();
        primaryStage.setTitle("JavaFX Sound Player");
        primaryStage.setScene(new Scene(new StackPane(), 300, 250));
        primaryStage.show();
    }
}