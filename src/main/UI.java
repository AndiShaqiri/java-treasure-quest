package main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;


public class UI {

	panel panel;
	Font font_ariel40;
	Font font_ariel80;

	Graphics2D g2D;

	
	public UI(panel panel) {
		
		this.panel =panel;	
		
		font_ariel40 = new Font("Ariel",Font.PLAIN,40);	
		font_ariel80 = new Font("Ariel",Font.BOLD,80);	
	
		
	}
	
	
	
	public void draw(Graphics2D g2D) {
		
		this.g2D = g2D;
		
		g2D.setFont(font_ariel80);
		g2D.setColor(Color.white);
		
		if(panel.GameState == panel.GamePlaying) {
	    //
		} else if(panel.GameState == panel.GameStoped) {
			
			drawPause();
			
		}	else if(panel.GameState == panel.GameDialog) {
			
			drawDialogScreen();
			
		}
	}
	
	public void drawDialogScreen() {
	
		int x = panel.TileSize *2;
		int y = panel.TileSize /2;
		
		int width = panel.screenWidth -(x*2);
		int height = panel.TileSize*4;
	
		drawSubWindow(x,y,width,height);
		
	}
	
	public void drawSubWindow(int x ,int y, int width,int height) {
		
		Color c = new Color(0,0,0);
		
		g2D.setColor(c);
		g2D.fillRoundRect(x, y, width, height,35,35);
		
		 c = new Color(255,255,255);
		 g2D.setStroke(new BasicStroke(5));
		g2D.setColor(c);
		g2D.drawRoundRect(x, y, width, height,35,35);
		
	}
	
	
	
	public void drawPause() {

		String text = "PAUSED";
		
		int x = GetCenteredX(text);
		int y = panel.screenHeight/2;
		
		
		
		g2D.drawString(text, x, y);
		
	}
	
	
	
	public int GetCenteredX(String text) {		
        
		int length = (int)g2D.getFontMetrics().getStringBounds(text, g2D).getWidth();
		
		
		
		int X = panel.screenWidth/2 - length/2;
		
		return X;
		
	}
	
	
	
	
	
}
	
	

