import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
public class Playlist {
// make an arraylist with songs in it    csv file>scanner>string>NEW SONG OBJECT
ArrayList<Song> plist = new ArrayList<>();
public Playlist() {

}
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
    plist.add(song);
}

public void rmSong(int i) {
    plist.remove(i);
}
public void mvSong(int f, int t) {
    Song tmp1 = plist.get(f);          
    Song tmp2 = plist.get(t);
    plist.set(f, tmp2);
    plist.set(t, tmp1);

}
public void saveList(File fname) {      // name, artist, genre, album, filename
    for (int i = 0; i < plist.size(); i++)
        try (PrintWriter writer = new PrintWriter("Songs.csv")) {
            writer.printf("%S|%S|%S|%S|%S", plist.get(i).getInfo('t'), plist.get(i).getInfo('g'),
             plist.get(i).getInfo('l'), plist.get(i).getInfo('n'));
        }
        catch (FileNotFoundException e) {
            System.err.println("File Write Error in " + fname);
        }
}
}
public static void main(String[] args) {
    
}