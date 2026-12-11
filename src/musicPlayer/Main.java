package musicPlayer;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        File folder = new File("src/musicPlayer/musics");
        File[] files = folder.listFiles();

        Player player = new Player();

        if (files == null) {
            System.out.println("Music folder not found");
            return;
        }

        // Folder dotorh buh duug unshih
        for (File file : files) {

            if (!file.isFile() ||
                    !file.getName().toLowerCase().endsWith(".wav")) {
                continue;
            }

            String path = file.getAbsolutePath();
            String name = file.getName().replaceFirst("(?i)\\.wav$", "");
            String[] parts = name.split("_", 2);

            String artist = "Unknown";
            String songName = name;

            if (parts.length == 2) {
                artist = parts[0];
                songName = parts[1];
            }

            try (AudioInputStream audio =
                         AudioSystem.getAudioInputStream(file)) {

                long duration = (long) (
                        audio.getFrameLength() /
                                audio.getFormat().getFrameRate()
                );

                if (duration <= 0) {
                    continue;
                }

                Song song = new Song(
                        artist, songName, duration, path
                );

                player.addSong(song);

            } catch (IOException | UnsupportedAudioFileException e) {
                System.out.println("Cannot read: " + file.getName());
            }
        }

        // Hereglegchiin menu
        try (Scanner sc = new Scanner(System.in)) {

            String res = "";

            while (!res.equals("Q")) {

                System.out.println("\n----- MUSIC PLAYER -----");
                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("N = Next");
                System.out.println("B = Previous");
                System.out.println("L = Playlist");
                System.out.println("C = Choose song");
                System.out.println("Q = Quit");
                System.out.print(": ");

                res = sc.next().trim().toUpperCase();

                switch (res) {
                    case "P" -> player.play();
                    case "S" -> player.stop();
                    case "R" -> player.reset();
                    case "N" -> player.playNext();
                    case "B" -> player.playPrevious();
                    case "L" -> player.viewAllSongs();

                    case "C" -> {
                        player.viewAllSongs();
                        System.out.print("Song number: ");

                        if (sc.hasNextInt()) {
                            player.selectSong(sc.nextInt() - 1);
                        } else {
                            sc.next();
                            System.out.println("Invalid number");
                        }
                    }

                    case "Q" -> player.close();

                    default -> System.out.println("Invalid choice");
                }
            }

        } finally {
            player.close();
        }

        System.out.println("Music Player closed");
    }
}