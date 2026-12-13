import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javafx.application.Application;
import javafx.util.Duration;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ListView;
// TO DO: Make skip/rewind work, view for playlist, save load playlists
public class mp3player extends Application {
    private String path;
    private MediaPlayer player;
    private Media sound;
    private String Dname;
    private String Dalbum;
    private String Dartist;
    private String Dgenre;
    private int index = 0;
    ArrayList<Song> plist = new ArrayList<>();
    @Override 
    public void start(Stage stage) {
        // new visual stuff goes here
        Button open = new Button("Open");
        Button play = new Button("Play");
        Button pause = new Button("Pause");
        Button stop = new Button("Stop");
        Button done = new Button("Done");
        Button edit = new Button("Edit song info");
        edit.setDisable(true);
        Button skip = new Button("Skip");
        Button rw = new Button("Rewind");
        Button viewplist = new Button("View Playlist");
        Label nplaying = new Label("Now Playing: " );
        Label boxesInfo = new Label("Boxes go: Title, Album, Artist, Genre");
        // Label helper = new Label("Nothing");


        // open button
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Pick MP3 files");
        chooser.getExtensionFilters().addAll(
        new ExtensionFilter("MP3 files", "*.mp3"));
        open.setOnAction(event -> {
            List <File> selectedFile = chooser.showOpenMultipleDialog(stage);
            if (selectedFile == null) {
                if (player == null) {
                player.stop();
                player.dispose();
                return;
                }
            }
            if (this.player != null) {
                player.stop();
                player.dispose();
            }
            
            for (File file : selectedFile) {
                this.path = file.getAbsolutePath();
                Song sng = new Song(Dname, Dalbum, Dartist, Dgenre, path);
                plist.add(sng);
                // helper.setText(this.path);
            }
            index = 0;
            playSong(index);
            edit.setDisable(this.path == null);

        });
        // playback controls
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
        skip.setOnAction(event -> {
            if (player == null) return;
            if (index + 1 < plist.size()) {
                index++;
                System.err.print(plist.size());
                playSong(index);
            }
        });
        rw.setOnAction(event -> {
            if (player == null) return;
            if (player.getCurrentTime().toSeconds() < 3) {
                if (index > 0) {
                    index--;
                    playSong(index);
                }
            }
            else player.seek(Duration.ZERO);
        });
        // edit system
        boxesInfo.setVisible(false);
        boxesInfo.setManaged(false);
        nplaying.setVisible(false);
        nplaying.setManaged(false);
        
        TextField title = new TextField();
        title.setVisible(false);
        title.setManaged(false);
        TextField album = new TextField();
        album.setVisible(false);
        album.setManaged(false);
        TextField artist = new TextField();
        artist.setVisible(false);
        artist.setManaged(false);
        TextField genre = new TextField();
        genre.setVisible(false);
        genre.setManaged(false);

        edit.setOnAction(event -> {
           title.setVisible(true);
           title.setManaged(true);
           album.setVisible(true);
           album.setManaged(true);
           artist.setVisible(true);
           artist.setManaged(true);
           genre.setVisible(true);
           genre.setManaged(true);
           done.setVisible(true);
           done.setManaged(true);
           boxesInfo.setVisible(true);
           boxesInfo.setManaged(true);
        });
        done.setVisible(false);
        done.setManaged(false);
        done.disableProperty().bind(
            title.textProperty().isEmpty()
        );
        done.setOnAction(event -> {
            title.setVisible(false);
            title.setManaged(false); 
            Dname = title.getText();
            album.setVisible(false);
            album.setManaged(false); 
            Dalbum = album.getText();
            artist.setVisible(false);
            artist.setManaged(false); 
            Dartist = artist.getText();
            genre.setVisible(false);
            genre.setManaged(false); 
            Dgenre = genre.getText();
            done.setVisible(false);
            done.setManaged(false);
            boxesInfo.setVisible(false);
            boxesInfo.setManaged(false);
            nplaying.setVisible(true);
            nplaying.setManaged(true);
            Song sng = new Song(Dname, Dalbum, Dartist, Dgenre, path);
            plist.set(this.index, sng);
            nplaying.setText("Now Playing: " + Dname);
        });

        // View playlist
        viewplist.setOnAction(event -> {
            plistWin();
        });

        // Add everything to layout
        stage.setTitle("JavaFX MP3 player");
        GridPane base = new GridPane();
        base.setHgap(10);
        base.setVgap(20);
        base.add(open, 1, 1);
        base.add(play, 1, 2);
        base.add(pause, 1, 3);
        base.add(stop, 1, 4);
        base.add(skip, 1, 5);
        base.add(rw, 1, 6);
        base.add(viewplist, 2, 1);
        base.add(edit, 2, 2);
        base.add(boxesInfo, 2, 3);
        base.add(title, 2, 4);
        base.add(album, 2, 5);
        base.add(artist, 2, 6);
        base.add(genre, 2, 7);
        base.add(done, 3, 1);
        // base.add(helper, 1, 7);

        stage.setScene(new Scene(base, 400, 350));
        stage.show();
    }

    private void playSong(int index) {
        if (player != null) {
            player.stop();
            player.dispose();            
            }
        Song song = plist.get(index);
        if (song == null) {
            player.stop();
            player.dispose();
        }
        if (song != null) {
            Song curSong = plist.get(index);
            String uri = new File(curSong.getPath()).toURI().toString();
            this.sound = new Media(uri);
            player = new MediaPlayer(sound);
            this.player.setOnEndOfMedia(() -> {
                if (index + 1 >= plist.size()) {
                    this.index = 0;
                    playSong(index);
                }
                else {
                    this.index++;
                    playSong(index);
                }
            });
            player.play();
        }
    }
    public void plistWin() {
        Stage plistStage = new Stage();
        plistStage.setTitle("Playlist Contents");
        Button save = new Button("Save");
        ListView<String> plistView = new ListView<>();
        for (Song sng1 : plist) {
            String data = sng1.getInfo();
            plistView.getItems().add(data);
            }
            
        VBox layout = new VBox(plistView);
        Scene scene = new Scene(layout,300,250);
        plistStage.setScene(scene);
        plistStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}