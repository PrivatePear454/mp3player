import java.io.File;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.control.Button;

public class mp3player extends Application {
    
    public void start(Stage stage) {
        Button b1 = new Button("Play");
        
        
        String path = "/home/jaredc/prog_2_fall/mp3player/Greater.mp3";
        Media sound = new Media(new File(path).toURI().toString());
        MediaPlayer mediaPlayer = new MediaPlayer(sound);
        
        // Media sound = new Media(path);
        // MediaPlayer mediaPlayer = new MediaPlayer(sound);

        // Play the audio
        mediaPlayer.play();
        stage.setTitle("JavaFX MP3 player");
        stage.setScene(new Scene(new StackPane(), 300, 250));
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}