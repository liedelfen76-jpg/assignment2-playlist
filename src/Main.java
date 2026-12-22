public class Main {
    public static void main(String[] args) {
        // 1. Invalid artist and invalid song
        Artist badArtist = new Artist("   ", "", 1800);
        Song badSong = new Song("", null, 5000);
        System.out.println("Invalid artist -> " + badArtist);
        System.out.println("Invalid song   -> " + badSong);
        System.out.println();

        // 2. Valid artists and songs (two songs by the same artist, one named after you)
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        Artist a2 = new Artist("Alan Wake", "rock", 2015);

        Song s1 = new Song("Nursaya", a1, 185);
        Song s2 = new Song("Moonlight", a1, 210);
        Song s3 = new Song("Midnight Drive", a2, 240);
        Song s4 = new Song("Echoes", a2, 195);

        // 3. Two playlists sharing one song object (s1)
        Playlist p1 = new Playlist("Morning Vibes", 5);
        Playlist p2 = new Playlist("Favorites", 5);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        p2.add(s1); // shared song
        p2.add(s4);

        // 4. Play at least 3 times and add likes
        p1.playAll();
        p1.playAll();
        p2.playAll();
        p1.playAll();

        s1.like();
        s1.like();
        s2.like();

        System.out.println("=== Playlist 1 Report ===");
        p1.printReport();
        System.out.println();

        System.out.println("=== Playlist 2 Report ===");
        p2.printReport();
        System.out.println();

        // 5. Proof that shared song has the same plays in both playlists
        System.out.println("Shared song plays in p1: " + p1.get(0).getPlays());
        System.out.println("Shared song plays in p2: " + p2.get(0).getPlays());
        System.out.println();

        // 6. moveUp, remove and mostPlayed
        p1.moveUp(2);
        System.out.println("After moveUp(2) on p1:");
        p1.printReport();
        System.out.println();

        Song removed = p1.remove(1);
        System.out.println("Removed from p1: " + removed);
        p1.printReport();
        System.out.println();

        System.out.println("Most played in p1: " + p1.mostPlayed());
        System.out.println("Most played in p2: " + p2.mostPlayed());
        System.out.println();

        // 7. Proof that getSongs() returns a copy
        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("After setting copy[0] = null, p1.get(0) is still: " + p1.get(0));
    }
}