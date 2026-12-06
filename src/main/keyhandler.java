package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class keyhandler implements KeyListener {
	
	public boolean UpKey, DownKey, LeftKey, RightKey;

	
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
