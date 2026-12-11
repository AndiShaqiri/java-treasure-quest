package main;

import javax.sound.sampled.AudioFormat;

/** Original notes and envelopes for the game's music and effects. */
final class RetroScore {
    private static final int RATE = 22_050;
    private static final double BEAT = 0.6; // 100 beats per minute
    private static final double TAU = Math.PI * 2;
    static final AudioFormat FORMAT = new AudioFormat(RATE, 16, 1, true, false);

    private RetroScore() {}

    static byte[] render(Sound.Cue cue) {
        double seconds = switch (cue) {
            case MUSIC -> BEAT * 32;
            case KEY -> 0.24;
            case DOOR -> 0.32;
            case BOOTS -> 0.43;
            case TREASURE -> 1.10;
        };
        float[] mix = new float[(int) Math.round(seconds * RATE)];
        switch (cue) {
            case MUSIC -> music(mix);
            case KEY -> {
                tone(mix, 0.00, 0.09, 76, 0.22, true);
                tone(mix, 0.07, 0.15, 84, 0.24, true);
            }
            case DOOR -> {
                tone(mix, 0.00, 0.08, 43, 0.22, false);
                tone(mix, 0.09, 0.10, 50, 0.23, false);
                tone(mix, 0.16, 0.15, 55, 0.21, true);
            }
            case BOOTS -> {
                int[] notes = {57, 62, 66, 69, 74};
                for (int i = 0; i < notes.length; i++) {
                    tone(mix, 0.066 * i, i == 4 ? 0.155 : 0.08, notes[i], 0.21, true);
                }
            }
            case TREASURE -> {
                int[] notes = {62, 69, 74, 78, 81};
                for (int i = 0; i < notes.length; i++) {
                    tone(mix, i * 0.115, i == 4 ? 0.62 : 0.15, notes[i], 0.21, true);
                }
                tone(mix, 0.46, 0.55, 62, 0.15, false);
                tone(mix, 0.46, 0.51, 69, 0.11, false);
            }
        }
        byte[] pcm = new byte[mix.length * 2];
        for (int i = 0; i < mix.length; i++) {
            int sample = Math.round(32_767 * Math.max(-1.0f, Math.min(1.0f, mix[i])));
            pcm[2 * i] = (byte) sample;
            pcm[2 * i + 1] = (byte) (sample >> 8);
        }
        return pcm;
    }

    private static void music(float[] mix) {
        // Eight bars in D major. Each melody column is an eighth note; -1 is a rest.
        int[][] melody = {
            {69, -1, 74, 76, 78, -1, 76, 74},
            {73, -1, 69, 71, 76, -1, 73, -1},
            {71, 74, 78, -1, 81, 78, 74, -1},
            {79, -1, 76, 74, 71, -1, 74, -1},
            {74, 76, 78, -1, 81, -1, 78, 76},
            {73, 76, 81, -1, 83, 81, 76, -1},
            {79, -1, 76, 74, 73, -1, 71, 73},
            {74, -1, 78, 76, 74, -1, 69, -1}
        };
        int[][] harmony = {
            {38, 50, 54, 57}, {45, 52, 57, 61}, {47, 54, 59, 62}, {43, 50, 55, 59},
            {38, 50, 54, 57}, {45, 52, 57, 61}, {43, 50, 55, 59}, {38, 50, 54, 57}
        };
        int[] arp = {1, 2, 3, 2, 1, 3, 2, 3};
        for (int bar = 0; bar < melody.length; bar++) {
            double start = bar * BEAT * 4;
            tone(mix, start, BEAT * 1.45, harmony[bar][0], 0.10, false);
            tone(mix, start + BEAT * 2, BEAT * 1.35, harmony[bar][1] - 12, 0.08, false);
            for (int step = 0; step < 8; step++) {
                double when = start + step * BEAT / 2;
                tone(mix, when, BEAT * 0.34, harmony[bar][arp[step]] + 12, 0.035, false);
                int pitch = melody[bar][step];
                if (pitch >= 0) {
                    boolean nextIsRest = step < 7 && melody[bar][step + 1] < 0;
                    tone(mix, when, BEAT * (nextIsRest ? 0.78 : 0.43), pitch, 0.10, true);
                }
            }
        }
    }

    private static void tone(float[] mix, double start, double seconds, int midi,
                             double volume, boolean bright) {
        int offset = (int) Math.round(start * RATE);
        int length = Math.min((int) Math.round(seconds * RATE), mix.length - offset);
        double omega = TAU * 440 * Math.pow(2, (midi - 69) / 12.0) / RATE;
        double attack = RATE * 0.009;
        double release = RATE * Math.min(0.065, seconds * 0.55);
        for (int i = 0; i < length; i++) {
            double phase = omega * i;
            double gain = Math.min(1.0, Math.min(i / attack, (length - 1 - i) / release));
            double signal = Math.sin(phase) + (bright
                ? 0.22 * Math.sin(3 * phase) + 0.08 * Math.sin(5 * phase)
                : 0.10 * Math.sin(2 * phase));
            mix[offset + i] += (float) (signal * volume * gain);
        }
    }
}
