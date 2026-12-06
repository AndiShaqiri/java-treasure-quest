package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class keyhandler implements KeyListener {
	
	public boolean UpKey, DownKey, LeftKey, RightKey;

	panel panel;
	
	
	public keyhandler(panel panel) {
		this.panel = panel;
	}
	
	
	
	
	public void keyTyped(KeyEvent e) {
		
		
	}


	public void keyPressed(KeyEvent e) {
		
		int code = e.getKeyCode();
		
		if(code == KeyEvent.VK_W) {
			UpKey= true;
		} 
		else if(code == KeyEvent.VK_S) {
			DownKey = true;
		} 
		else if(code == KeyEvent.VK_D) {
			RightKey = true;
		} 
		else if(code == KeyEvent.VK_A) {
			LeftKey = true;
		}
		else if(code == KeyEvent.VK_P) {
			if(panel.GameState == panel.GamePlaying) {
				panel.GameState = panel.GameStoped;
			} else if(panel.GameState == panel.GameStoped) {
				panel.GameState = panel.GamePlaying;
			}
				
			
		}
		
	}

	
	public void keyReleased(KeyEvent e) {
		
		int code = e.getKeyCode();
		
		if(code == KeyEvent.VK_W) {
			this.UpKey=false;
		} 
		else if(code == KeyEvent.VK_S) {
			this.DownKey = false;
		} 
		else if(code == KeyEvent.VK_D) {
			this.RightKey = false;
		} 
		else if(code == KeyEvent.VK_A) {
			this.LeftKey = false;
		}
		
	}

	
	
}
