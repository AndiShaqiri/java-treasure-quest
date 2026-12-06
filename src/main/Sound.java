package main;


import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;


public class Sound {

	Clip clip;
	
	URL url[] = new URL[30];
	
	public Sound() {
		
		url[0] = getClass().getResource("/sound/2D_game_music.wav");
		url[1] = getClass().getResource("/sound/classiccoin.wav");
		url[2] = getClass().getResource("/sound/fanfare.wav");
		url[3] = getClass().getResource("/sound/powerup.wav");
		url[4] = getClass().getResource("/sound/unlock.wav");
		
	}
	
	public void setFiles(int i) {
		
		try {
			AudioInputStream ais = AudioSystem.getAudioInputStream(url[i]);
			clip = AudioSystem.getClip();
			clip.open(ais);
			
		}catch (Exception e) {		
			
		}
	}
	
	public void SoundPlay() {
		
		clip.start();
		
	}
	
    public void SoundLoop() {
    	
    	clip.loop(clip.LOOP_CONTINUOUSLY);
		
	}
	
    public void SoundEnd() {
		
    	clip.stop();
    	
	}
	
	
}
