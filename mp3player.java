import java.io.File;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.control.Button;
// needs to: take song object, write to csv, each csv is a playlist when saved
// this needs to: have a view with play pause rewind skip stop also add song/playlist
public class mp3player extends Application {
    private String path;
    private MediaPlayer player;
    private Media sound;
    @Override 
    public void start(Stage stage) {
        
        Button open = new Button("Open");
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Pick an MP3 file");
        chooser.getExtensionFilters().addAll(
        new ExtensionFilter("MP3 files", "*.mp3"));
        open.setOnAction(event -> {
            File selectedFile = chooser.showOpenDialog(stage);
            if (selectedFile == null) {
                player.stop();
                player.dispose();
            }
            if (this.player != null) {
                player.stop();
                player.dispose();
            }
            this.path = selectedFile.getAbsolutePath();
            this.sound = new Media(new File(path).toURI().toString());
            player = new MediaPlayer(sound);
        });
         
        Button play = new Button("Play");
        Button pause = new Button("Pause");
        Button stop = new Button("Stop");
        play.setOnAction(event -> {
            if (player == null) return;
            player.play();
        });
        pause.setOnAction(event -> {
            if (player == null) return;
            player.pause();
        });
        stop.setOnAction(event -> {
            if (player == null) return;
            player.stop();
        });
        // Play the audio
        stage.setTitle("JavaFX MP3 player");
        VBox base = new VBox(20);
        base.getChildren().addAll(play, pause, stop, open);
        stage.setScene(new Scene(base, 300, 250));
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}