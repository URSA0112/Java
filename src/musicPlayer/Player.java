package musicPlayer;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

class Player {
    private Song[] songs;
    private int songCount;
    private int currentSong;
    private Clip clip;

    Player() {
        this.songs = new Song[100];
        this.songCount = 0;
        this.currentSong = 0;
    }

    void addSong(Song song) {
        if (songCount == songs.length) {
            System.out.println("Playlist is full");
            return;
        }

        songs[songCount] = song;
        songCount++;
    }

    // Odoogiin duug Clip dotor achaalah
    private boolean loadSong() {
        close();

        if (songCount == 0) {
            System.out.println("No songs available");
            return false;
        }

        File file = new File(getCurrentSongPath());

        try (AudioInputStream audio =
                     AudioSystem.getAudioInputStream(file)) {

            clip = AudioSystem.getClip();
            clip.open(audio);
            return true;

        } catch (IOException | UnsupportedAudioFileException |
                 LineUnavailableException e) {

            close();
            System.out.println("Cannot play: " + file.getName());
            return false;
        }
    }

    void play() {
        if (clip == null && !loadSong()) {
            return;
        }

        if (clip.getFramePosition() >= clip.getFrameLength()) {
            clip.setMicrosecondPosition(0);
        }

        clip.start();
        songs[currentSong].printSong();
    }

    void stop() {
        if (clip != null) {
            clip.stop();
        }
    }

    void reset() {
        if (clip != null) {
            clip.setMicrosecondPosition(0);
        }
    }

    void playNext() {
        if (songCount == 0) {
            return;
        }

        currentSong = (currentSong + 1) % songCount;

        if (loadSong()) {
            play();
        }
    }

    void playPrevious() {
        if (songCount == 0) {
            return;
        }

        currentSong = (currentSong - 1 + songCount) % songCount;

        if (loadSong()) {
            play();
        }
    }

    String getCurrentSongPath() {
        return songs[currentSong].getFilePath();
    }

    void viewAllSongs() {
        for (int i = 0; i < songCount; i++) {
            System.out.print((i + 1) + ". ");
            songs[i].printSong();
        }
    }

    void selectSong(int index) {
        if (index < 0 || index >= songCount) {
            System.out.println("Invalid song number");
            return;
        }

        currentSong = index;

        if (loadSong()) {
            play();
        }
    }

    void close() {
        if (clip != null) {
            clip.stop();
            clip.close();
            clip = null;
        }
    }
}