package main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import object.OBJ_Key;

public class UI {

	panel panel;
	Font font_ariel40;
	Font font_ariel80;
	BufferedImage KeyImage;
	public String showMessage;
	public Boolean MessageOn = false;
    int NotiTime = 0;
    public Boolean GameEnd = false;
	
	public UI(panel panel) {
		
		this.panel =panel;	
		font_ariel40 = new Font("SansSerif",Font.PLAIN,40);	
		font_ariel80 = new Font("SansSerif",Font.BOLD,80);	
		OBJ_Key key = new OBJ_Key();
		KeyImage = key.Image;
		
	}
	
	public void draw(Graphics2D g2D) {
		
		if(GameEnd == true) {
			
			
			
			
			int x;
			int y;
			
			String Endtext;
			
			int StringWidth;
			
			g2D.setFont(font_ariel40);
			
		    Endtext ="You found the treasure!";
			
			StringWidth = (int) g2D.getFontMetrics().getStringBounds(Endtext, g2D).getWidth();
			
			x = panel.screenWidth/2 - StringWidth/2;
			y = panel.screenHeight/4;
			
			
			g2D.setColor(Color.white);
			g2D.drawString(Endtext, x, y);
			
			g2D.setFont(font_ariel80);
			
			Endtext = "Congratulations";
			
			StringWidth = (int) g2D.getFontMetrics().getStringBounds(Endtext, g2D).getWidth();
			
			x = panel.screenWidth/2 - StringWidth/2;
			y = panel.screenHeight/2 + panel.TileSize*2;
			
			
			g2D.setColor(Color.yellow);
			g2D.drawString(Endtext, x, y);
			
			
			
			
			panel.GameThread = null;
			
		}else {
			g2D.setFont(font_ariel40);
			g2D.setColor(Color.white);
			g2D.drawImage(KeyImage,20,15, panel.TileSize,panel.TileSize,null);
			g2D.drawString("x "+ panel.player.KeyNum, 70, 54);
			
			if(MessageOn == true) {
			 
				  g2D.setFont(g2D.getFont().deriveFont(20F));
					g2D.drawString(showMessage, 10, panel.TileSize*4);
					NotiTime++;
					
					 if(NotiTime> 90) {
						 MessageOn = false;
						 NotiTime = 0;
			  }
				
			}
		}
		
		
		
		
	}
	
	
}
