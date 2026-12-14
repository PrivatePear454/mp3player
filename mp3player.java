import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.PrintWriter;

import javafx.application.Application;
import javafx.util.Duration;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ListView;
// TO DO: edit song info writes filename
public class mp3player extends Application {
    private String path;
    private MediaPlayer player;
    private Media sound;
    private String Dname;
    private String Dalbum;
    private String Dartist;
    private String Dgenre;
    private String currPath;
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
        Label boxesInfo = new Label("Boxes go: Title, Album, Artist, Genre");
        Label num = new Label("Songs in playlist: 0");


        // open button
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Pick MP3 files");
        chooser.getExtensionFilters().addAll(
        new ExtensionFilter("MP3 files", "*.mp3"));
        open.setOnAction(event -> {
            List <File> selectedFile = chooser.showOpenMultipleDialog(stage);
            if (selectedFile == null) {
                if (player != null) {
                    return;
                }
                else {
                player.stop();
                player.dispose();
                return;
                }
            }
            
            for (File file : selectedFile) {
                this.path = file.getAbsolutePath();
                String title = file.getName();
                Song sng = new Song(title, "Unknown", "Unkown", "Unkown", currPath);
                plist.add(sng);
            }
            if (player == null) {
                index = 0;
                playSong(index);
            }
            
            edit.setDisable(this.path == null);
            num.setText("Songs in playlist: " + plist.size());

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
        done.setOnAction(event -> {
            title.setVisible(false);
            title.setManaged(false);
            if (!(title.getText() == null)) Dname = title.getText();
            album.setVisible(false);
            album.setManaged(false); 
            if (!(album.getText() == null)) Dalbum = album.getText();
            artist.setVisible(false);
            artist.setManaged(false); 
            if (!(artist.getText() == null)) Dartist = artist.getText();
            genre.setVisible(false);
            genre.setManaged(false); 
            if (!(genre.getText() == null)) Dgenre = genre.getText();
            done.setVisible(false);
            done.setManaged(false);
            boxesInfo.setVisible(false);
            boxesInfo.setManaged(false);
            Song sng = new Song(Dname, Dalbum, Dartist, Dgenre, path);
            plist.set(this.index, sng);
        });

        // View playlist
        viewplist.setOnAction(event -> {
            plistWin();
            num.setText("Songs in playlist: " + plist.size());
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
        base.add(num, 3, 2);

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
            return;
        }
        if (song != null) {
            Song curSong = plist.get(index);
            File file = new File(curSong.getPath()); 
            String uri = file.toURI().toString();
            currPath = file.getPath();
            this.sound = new Media(uri);
            player = new MediaPlayer(sound);
            this.player.setOnEndOfMedia(() -> {
                if (this.index + 1 >= plist.size()) {
                    this.index = 0;
                    playSong(this.index);
                }
                else {
                    this.index++;
                    playSong(this.index);
                }
            });
            player.play();
        }
    }
    public void plistWin() {
        Stage plistStage = new Stage();
        plistStage.setTitle("Playlist Contents");
        Button save = new Button("Save");
        Button load = new Button("Load");
        Label info = new Label("You shouldn't see this...");
        info.setVisible(false);
        info.setManaged(false);
        TextField name = new TextField();
        name.setVisible(false);
        name.setManaged(false);
        save.setOnAction(event -> {
            info.setVisible(false);
            info.setManaged(false);
            name.setVisible(true);
            name.setManaged(true);
            name.setOnAction(event1 -> {        //write to csv
                String n = name.getText();
                    if (!(n.contains(".csv"))) n+=".csv";
    
                    try (PrintWriter writer = new PrintWriter(n)) {
                        writer.println("Name,Album,Artist,Genre,Path");
                        for (Song sng2 : plist) {
                            writer.println(sng2.getInfo() + "|" + sng2.getPath());
                        }
                    }
                    catch (FileNotFoundException e) {
                        System.err.println("File Write Error in ");
                    }

                    info.setText("Saved to " + n);
                    name.setVisible(false);
                    name.setManaged(false);
                    info.setVisible(true);
                    info.setVisible(true);
            });
            
        });
        load.setOnAction(event -> {   //Load from csv, want to make it update view
            info.setVisible(false);
            info.setManaged(false);
            name.setVisible(true);
            name.setManaged(true);
            name.setOnAction(event1 -> {
                plist.clear();
                index = 0;
                File file = new File(name.getText());
                try (Scanner scan = new Scanner(file)) {
                    if (!(scan.hasNextLine())) return;
                    scan.nextLine();
                    plist.clear();
                    while (scan.hasNextLine()) {
                        String rawdata = scan.nextLine();
                        String[] snginfo = rawdata.split("\\|");
                        Song sng = new Song(snginfo[0], snginfo[1], snginfo[2], snginfo[3], snginfo[4]);
                        plist.add(sng);
                    }
                }
                catch (FileNotFoundException e) {
                    System.err.println("File load error");
                    return;
                }
                name.setVisible(false);
                name.setManaged(false);
                info.setText("Loaded " + name.getText());
                info.setVisible(true);
                info.setManaged(true);
                if (!(player == null)) {
                    player.stop();
                    player.dispose();
                }
                playSong(index);

            });
        });
        ListView<String> plistView = new ListView<>();
        for (Song sng1 : plist) {
            String data = sng1.getInfo();
            plistView.getItems().add(data + "|" + sng1.getPath());
            }        

        HBox layout2 = new HBox(save, name, info, load);
        VBox layout1 = new VBox(plistView, layout2);
        Scene scene = new Scene(layout1,300,250);
        plistStage.setScene(scene);
        plistStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}

// AI Disclaimer: An Artifical General Intelligence (AGI) model was used to aid in the learning
// of JavaFX and for debugging purposes. All code was written and verified by me, a human.