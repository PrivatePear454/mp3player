import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.File;
// want to copy actual wav file into same directory + add sng file for info
public class Song(File filename) {
    private String name = null;
    private String album = null;
    private String artist = null;
    private String genre = null;
    private final String fname = filename + ".sng"; 
    
    public Song(String name) {
        try (PrintWriter writer = new PrintWriter(name + ".song");) {
        writer.println("Songfile used in Java mp3 player.");
        writer.println(name + "=title");
        writer.println(artist + "=artist");
        writer.println(album + "=album");
        writer.println(genre + "=genre");
        }
        catch (FileNotFoundException e) {
            System.out.println("File Error");
        }
        }

    public void editSong(char var, String data) {
        String artist = null;
        String genre = null;
        String album = null;
        String name = null;
        if (var == 't') {
            artist = data;
           
        }
        if (var == 'g') {
            genre = data;
          
        }
        if (var == 'l') {
            album = data;
           
        }
        if (var == 'n') {
            name = data;
           
        }

    }
}
