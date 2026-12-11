package main;

import java.util.EnumMap;
import java.util.EnumSet;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.LineUnavailableException;

/** Plays synthesized game sounds. The game can still run without an audio device. */
public final class Sound {
    public enum Cue { MUSIC, KEY, DOOR, BOOTS, TREASURE }

    private final EnumMap<Cue, Clip> clips = new EnumMap<>(Cue.class);
    private final EnumSet<Cue> unavailable = EnumSet.noneOf(Cue.class);

    public synchronized void play(Cue cue) {
        Clip clip = clipFor(cue);
        if (clip != null) {
            clip.stop();
            clip.setFramePosition(0);
            if (cue == Cue.MUSIC) {
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            } else {
                clip.start();
            }
        }
    }

    public synchronized void stop(Cue cue) {
        Clip clip = clips.get(cue);
        if (clip != null) {
            clip.stop();
        }
    }

    private Clip clipFor(Cue cue) {
        if (unavailable.contains(cue)) {
            return null;
        }
        Clip cached = clips.get(cue);
        if (cached != null) {
            return cached;
        }

        Clip clip = null;
        try {
            clip = (Clip) AudioSystem.getLine(new DataLine.Info(Clip.class, RetroScore.FORMAT));
            byte[] pcm = RetroScore.render(cue);
            clip.open(RetroScore.FORMAT, pcm, 0, pcm.length);
            clips.put(cue, clip);
            return clip;
        } catch (LineUnavailableException | IllegalArgumentException | SecurityException ex) {
            if (clip != null) {
                clip.close();
            }
            unavailable.add(cue);
            System.err.println("Audio unavailable for " + cue + ": " + ex.getMessage());
            return null;
        }
    }
}
