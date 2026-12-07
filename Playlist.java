package mp3player;
import java.util.ArrayList;
public class Playlist {
// make an arraylist with songs in it
ArrayList<song> plist = new ArrayList<>();


public void addSong(Song song) {
    plist.add(song);
}
public void rmSong(int i) {
    plist.remove(i);
}
public void mvSong(int f, int t) {

}
public void delete() {

}
}