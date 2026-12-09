public class Song {
    private String name = null;
    private String album = null;
    private String artist = null;
    private String genre = null;
    
    public Song(String name, String album, String artist, String genre) {
        this.name = name;
        this.album = album;
        this.artist = artist;
        this.genre = genre;
    }

    public String getInfo(char var) {
        if (var == 't') return artist;
        if (var == 'g') return genre;
        if (var == 'l') return album;
        if (var == 'n') return name;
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
