package object;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import main.panel;

public class SuperObject {

	public BufferedImage Image;
	public int WorldX , WorldY;
	public boolean Collision = false;
	public String name;
	public Rectangle SolidSpace = new Rectangle(0,0,48,48);
   public int DefaultSolidSpaceX = 0;
   public int DefaultSolidSpaceY = 0;
  
	
	
	
	public void draw(Graphics2D g2D, panel panel) {
		
		int Worldcol = 0;
		int Worldrow = 0;
		
		
		while (Worldcol < panel.maxWorldCol && Worldrow < panel.maxWorldRow) {
			
		
			
			int screenX = WorldX - panel.player.WorldX + panel.player.ScreenX ;
			int screenY = WorldY - panel.player.WorldY + panel.player.ScreenY ;
			
			g2D.drawImage(Image, screenX, screenY, panel.TileSize, panel.TileSize,null);
			
			Worldcol++;
			
			
			if(Worldcol == panel.maxWorldCol) {
				
				Worldcol = 0;
				Worldrow++;
							}
		
	}
	
	
}}
