public class Main {
    public static void main(String[] args) {

        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        Artist a2 = new Artist("Dim Star", "rock", 2005);

        Song s1 = new Song("Sunrise", a1, 185);
        Song s2 = new Song("Night Drive", a1, 240);
        Song s3 = new Song("Symbat", a2, 200);
        Song s4 = new Song("Echo", a2, 150);

        Artist badArtist = new Artist("", "", 1800);
        Song badSong = new Song("", null, -5);
        System.out.println("Invalid artist -> " + badArtist);
        System.out.println("Invalid song -> " + badSong);
        // два плейлиста с одной общей песней s1
        Playlist p1 = new Playlist("Morning", 5);
        Playlist p2 = new Playlist("Workout", 5);
        p1.add(s1);
        p1.add(s2);
        p1.add(s3);
        p2.add(s1);
        p2.add(s4);

// проигрываем 3 раза и ставим лайки
        p1.playAll();
        p1.playAll();
        p1.playAll();
        s1.like();
        s1.like();
        s3.like();

// отчёты
        p1.printReport();
        p2.printReport();

// доказательство: у общей песни одинаковые plays в обоих плейлистах
        System.out.println("Shared song in p1: " + p1.get(0).getPlays());
        System.out.println("Shared song in p2: " + p2.get(0).getPlays());

// moveUp, remove, mostPlayed
        p1.moveUp(2);
        p1.printReport();
        Song removed = p1.remove(0);
        System.out.println("Removed: " + removed);
        System.out.println("Most played: " + p1.mostPlayed());

        // доказательство, что getSongs() возвращает копию
        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("Most played: " + p1.mostPlayed());
    }
}

