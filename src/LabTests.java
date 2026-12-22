public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Artist a = new Artist("Aru Nova", "pop", 2018);
        check("normal artist fields and isActiveIn",
                a.getName().equals("Aru Nova") && a.isActiveIn(2020) && !a.isActiveIn(2015));

        Song s1 = new Song("Track 1", a, 185);
        s1.play();
        s1.play();
        check("normal song duration, play, like, likeRate",
                s1.duration().equals("3:05") && s1.like() && s1.likeRate() == 0.5);

        Playlist p = new Playlist("Mix", 5);
        Song s2 = new Song("Track 2", a, 120);
        p.add(s1);
        p.add(s2);
        check("normal playlist add, moveUp, remove",
                p.moveUp(1) && p.get(0) == s2 && p.remove(0) == s2 && p.getCount() == 1);

        // Boundary cases
        Artist aYear = new Artist("Classic", "jazz", 1900);
        check("boundary debutYear 1900 is valid", aYear.getDebutYear() == 1900);

        Song sZero = new Song("Silent", a, 1);
        check("boundary like with 0 plays returns false and likeRate is 0.0",
                !sZero.like() && sZero.likeRate() == 0.0);

        Playlist pCap = new Playlist("Big", 500);
        Playlist pSmall = new Playlist("Small", 0);
        check("boundary playlist capacity clamped to 1 and 100",
                pCap.getCapacity() == 100 && pSmall.getCapacity() == 1);

        // Invalid cases
        Artist badArtist = new Artist("  ", null, 2030);
        check("invalid artist defaults",
                badArtist.getName().equals("Unknown artist")
                        && badArtist.getGenre().equals("other")
                        && badArtist.getDebutYear() == 0
                        && !badArtist.isActiveIn(2026));

        Song badSong = new Song("", null, 4000);
        check("invalid song defaults and unknown duration",
                badSong.getTitle().equals("Untitled")
                        && badSong.getArtist().getName().equals("Unknown artist")
                        && badSong.getSeconds() == 0
                        && badSong.duration().equals("-:--"));

        p.add(s1); // already inside
        check("invalid playlist duplicate add and bad indexes",
                !p.add(s1) && !p.add(null) && p.get(-1) == null && p.remove(10) == null && !p.moveUp(0));

        // Copy check
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", p.get(0) == s1);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}