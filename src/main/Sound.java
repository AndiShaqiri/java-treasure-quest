package main;

import java.io.IOException;
import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Sound {
    private Clip clip;
    private final String[] paths = {
        "/sound/2D_game_music.wav",
        "/sound/classiccoin.wav",
        "/sound/fanfare.wav",
        "/sound/powerup.wav",
        "/sound/unlock.wav"
    };

    public void setFiles(int i) {
        SoundEnd();
        URL resource = getClass().getResource(paths[i]);
        if (resource == null) {
            System.err.println("Audio not found: " + paths[i]);
            return;
        }

        Clip next = null;
        try (AudioInputStream audio = AudioSystem.getAudioInputStream(resource)) {
            next = AudioSystem.getClip();
            next.open(audio);
        } catch (IOException | UnsupportedAudioFileException | LineUnavailableException
                 | IllegalArgumentException | SecurityException ex) {
            if (next != null) {
                next.close();
            }
            System.err.println("Audio unavailable: " + paths[i] + " (" + ex.getMessage() + ")");
            return;
        }
        clip = next;
    }

    public void SoundPlay() {
        if (clip != null) {
            clip.start();
        }
    }

    public void SoundLoop() {
        if (clip != null) {
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    public void SoundEnd() {
        if (clip != null) {
            clip.stop();
            clip.close();
            clip = null;
        }
    }
}
