package musicPlayer;

class Song {
    private String artist;
    private String songName;
    private long duration;
    private String filePath;

    Song(String artist, String songName, long duration, String filePath) {

        if (artist == null || artist.isBlank()) {
            artist = "Unknown";
        }
        if (songName == null || songName.isBlank()) {
            songName = "Anything";
        }
        if (duration <= 0) {
            throw new IllegalArgumentException("Invalid duration");
        }
        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("Music path is required");
        }

        this.artist = artist;
        this.songName = songName;
        this.duration = duration;
        this.filePath = filePath;
    }

    void printSong() {
        String durationFormatted = String.format("%02d:%02d", duration / 60, duration % 60);
        System.out.println(songName + " - " + artist + " - " + durationFormatted);
    }

    String showSongName(){
        return songName;
    }

    String getFilePath() {
        return filePath;
    }
}
