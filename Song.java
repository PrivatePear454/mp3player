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


    public String getInfo(char var) {
        if (var == 't') return artist;
        if (var == 'g') return genre;
        if (var == 'l') return album;
        if (var == 'n') return name;
        if (var == 'p') return path;
        else return null;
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
