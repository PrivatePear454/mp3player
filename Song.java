import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Song {
    private String name = null;
    private String album = null;
    private String artist = null;
    private String genre = null;
    private String path = null;
    
    public Song(String name, String album, String artist, String genre, String path) {
        this.name = name;
        this.album = album;
        this.artist = artist;
        this.genre = genre;
        this.path = path;

        try (PrintWriter writer = new PrintWriter("Songs.csv")) {
            writer.printf("%S|%S|%S|%S|%S", this.name, this.album, this.artist, this.genre, this.path);
        }
        catch (FileNotFoundException e) {
            System.err.println("File Write Error in ");
        }
    }

    public String getPath() {
        return path;
    }

    public String getInfo() {
        String raw = "%S, %S, %S, %S";
        String data = String.format(raw, name, album, artist, genre);
        return data;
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
