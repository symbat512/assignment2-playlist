public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;

    public Playlist(String name, int capacity) {
        this.name = (name == null || name.isBlank()) ? "New playlist" : name;
        int size = capacity;
        if (capacity < 1) {
            size = 1;
        } else if (capacity > 100) {
            size = 100;
        }
        this.songs = new Song[size];
        this.count = 0;
    }
}