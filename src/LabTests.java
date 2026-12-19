public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        Artist a = new Artist("Aru", "pop", 2018);
        Song s = new Song("Sun", a, 185);
        Playlist p = new Playlist("P", 2);

        // normal
        check("duration 185 is 3:05", s.duration().equals("3:05"));
        s.play();
        check("play increases plays", s.getPlays() == 1);
        check("add works", p.add(s));

        // boundary
        check("year 1900 kept", new Artist("X", "g", 1900).getDebutYear() == 1900);
        check("year 1899 becomes 0", new Artist("X", "g", 1899).getDebutYear() == 0);
        check("capacity 0 becomes 1", new Playlist("Q", 0).getCapacity() == 1);

        // invalid
        check("duplicate add rejected", !p.add(s));
        check("null artist becomes unknown", new Song("T", null, 10).getArtist().getName().equals("Unknown artist"));
        Song fresh = new Song("F", a, 100);
        check("like without play rejected", !fresh.like());

        // copy
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", p.get(0) == s);

        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}