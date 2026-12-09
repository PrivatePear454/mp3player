import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
public class Playlist {
// make an arraylist with songs in it    csv file>scanner>string>NEW SONG OBJECT
ArrayList<Song> plist = new ArrayList<>();

public void readList(File filename) {
    try (Scanner scanner = new Scanner(filename)) {
        while (scanner.hasNextLine()) {
        if (scanner.hasNextLine()) {
            String[] data = scanner.nextLine().split("|");
            plist.add(new Song(data[0], data[3], data[1], data[2]));
        }
    }
    }
    catch (FileNotFoundException e) {
        System.err.println("File Read Error in " + filename);
    }    
    try (Scanner scanner = new Scanner(filename)) {
        String s = null;
        if (scanner.hasNextLine()) {
            s = scanner.nextLine();
        }
        s.split("|");
    }
    catch (FileNotFoundException e) {
        System.err.println("File Read Error in " + filename);
    }
}


public void addSong(Song song) {
    try (PrintWriter writer = new PrintWriter("Songs.csv")) {
        writer.printf("%S,%S,%S,%S,%S", filename, Song.getInfo('t'), genre, album, name);
    }
    catch (FileNotFoundException e) {
        System.err.println("File Write Error in " + filename);
    }
    // plist.add(song);
}
public void rmSong(int i) {
    plist.remove(i);
}
public void mvSong(int f, int t) {

}
public void saveList(File fname) {


}
}
public static void main(String[] args) {
    
}