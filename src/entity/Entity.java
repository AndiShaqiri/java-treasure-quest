package entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;

import java.awt.image.BufferedImage;

import main.panel;

public class Entity {
	
	panel panel;
	public int WorldX , WorldY;
	public int speed ;
	
	BufferedImage upLeft1,upLeft2,upLeft3,upLeft4,upLeft5,
	upRight1,upRight2,upRight3,upRight4,upRight5,
	left1,left2,left3,left4,left5,
	right1,right2,right3,right4,right5,
	downLeft1,downLeft2,downLeft3,downLeft4,downLeft5,
	downRight1,downRight2,downRight3,downRight4,downRight5,
	stillLeft,stillRight,stillLeftUp,stillRightUp;

	public String Direction;
	public String PreviusDirection;
	int StandCounter = 0;
	int TimesStill = 0;
	int TimesStill2 = 0;
	int FrameNum = 0;
	
	int timesMovesNpc = 0;
	
	
	public Rectangle SolidSpace = new Rectangle(0,0,48,48);
	public boolean collisionOn ;
	public int DefaultSolidSpaceX ;
	public int DefaultSolidSpaceY ;
	
	int SpriteCounter = 0;

	int SpriteNum = 1;
	
	
	public Entity(panel panel) {
		
		this.panel = panel;
		
	}
	
	
	public void setAction() {}
	
	public void update() {
		
		setAction();
		
	 collisionOn = false;
	 panel.CoCh.checkTile(this);
	 panel.CoCh.checkObjectsCollison(this,false);
	 panel.CoCh.checkPlayer(this);

	 
	 if (collisionOn == false) {
			switch(Direction) {
			case"UpRight": WorldY -= speed; break;
			case"UpLeft": WorldY -= speed; break;
			case"DownRight":  WorldY += speed; break;
			case"DownLeft":  WorldY += speed; break;
			case"Right":  WorldX += speed; break;
			case"Left":  WorldX -= speed; break;
			}	
	 }
	 
	 //Sprites 
		SpriteCounter++;
		if(SpriteCounter > 14) {
			if(SpriteNum == 1) {
				SpriteNum = 2;
			} else if(SpriteNum == 2) {
				SpriteNum = 3;
			} else if(SpriteNum == 3) {
				SpriteNum = 4;
			}else if(SpriteNum == 4) {
				SpriteNum = 1;
			}
			SpriteCounter = 0;
		}
			
	
	 
		
	}
	
     public void draw(Graphics2D g2D) {
    	
		
		int Worldcol = 0;
		int Worldrow = 0;
		
		
		while (Worldcol < panel.maxWorldCol && Worldrow < panel.maxWorldRow) {
			
			BufferedImage image = null;
			int screenX = WorldX - panel.player.WorldX + panel.player.ScreenX ;
			int screenY = WorldY - panel.player.WorldY + panel.player.ScreenY ;
	    	
	    	
	    	
	    	switch(Direction) {
	    	case("Right"):
	    		if(SpriteNum == 1) {
	    			image = right1;
	    			
	    		}
	    	if(SpriteNum == 2) {
				image = right2;
			}
	    	if(SpriteNum == 3) {
				image = right3;
			}
	    	if(SpriteNum == 4) {
				image = right2;
			}
	    	


	    	
	    		
	    	     break;
	    	case("Left"):
	    		if(SpriteNum == 1) {
	    			image = left1;
	    		}
	    	if(SpriteNum == 2) {
	    		image = left2;
			}
	    	if(SpriteNum == 3) {
	    		image = left3;
			}
	    	if(SpriteNum == 4) {
				image = left2;
			}
	    	
	    	
	    		
	    	     break;
	    	case("UpRight"):
	    		if(SpriteNum == 1) {
	    			image = upRight1;
	    		}
	    	if(SpriteNum == 2) {
	    		image = upRight2;
			}
	    	if(SpriteNum == 3) {
	    		image = upRight3;
			}
	    	if(SpriteNum == 4) {
				image = upRight2;
			}
	    	
	    		
	    	     break;
	    	     
	    	case("UpLeft"):
	    		if(SpriteNum == 1) {
	    			image = upLeft1;
	    		}
	    	if(SpriteNum == 2) {
	    		image = upLeft2;
			}
	    	if(SpriteNum == 3) {
	    		image = upLeft3;
			}
	    	if(SpriteNum == 4) {
				image = upLeft2;
			}
	    	
	    		
	    	     break;  
	    	   
	    	     
	    	     
	    	case("DownRight"):
	    		if(SpriteNum == 1) {
	    			image = downRight1;
	    		}
	    	if(SpriteNum == 2) {
	    		image = downRight2;
			}
	    	if(SpriteNum == 3) {
	    		image = downRight3;
			}
	    	if(SpriteNum == 4) {
				image = downRight2;
			}
	    	
	    		
	    	     break;  
	    	
	    	
	    	 case("DownLeft"):
	    			if(SpriteNum == 1) {
	    				image = downLeft1;
	    			}
	    		if(SpriteNum == 2) {
	    			image = downLeft2;
	    		}
	    		if(SpriteNum == 3) {
	    			image = downLeft3;
	    		}
	    		if(SpriteNum == 4) {
	    			image = downLeft2;
	    		}
	        	
	    		break; 
	    		
	    		
	    		
	    	//If Entity Still	
	    	 case"Still":
	    			
	    		 if(TimesStill == 0) {
	    		
	    			 if(TimesStill2 == 0) {
	    				 if (PreviusDirection == "Right"||PreviusDirection == "DownRight") {	
	    	 					image= right3;
	    	 				} 
	    	 				if (PreviusDirection == "Left"||PreviusDirection == "DownLeft") {
	    	 					image = left3;
	    	 				}
	    	 				if (PreviusDirection == "UpLeft") {
	    	 					image = upLeft3;
	    	 				}
	    	 				if (PreviusDirection == "UpRight") {
	    	 					image = upRight3;
	    	 				}
	    	 				if(FrameNum >= 30) {
	    	 					System.out.println("mnsdf");
	    	 					  TimesStill2 = 10;
	    	 		 			  TimesStill++;
	    	 		 	    }
	    			  }
	    			 
	    			
	 				
	    		 }
	    		 if(FrameNum >= 30) {
	    			 
	    			  if(TimesStill == 1) {
	    					
	    				
	        			if (PreviusDirection == "Right"||PreviusDirection == "DownRight") { 					
	      					image= stillRight;
	      				} 
	      				if (PreviusDirection == "Left"||PreviusDirection == "DownLeft") {
	      					image = stillLeft;
	      				}
	      				if (PreviusDirection == "UpLeft") {
	      					image = stillLeftUp;
	      				}
	      				if (PreviusDirection == "UpRight") {
	      					image = stillRightUp;
	      				}
	      				
	      				
	      				TimesStill2--;
	        		  }
	    			  if(TimesStill2 == 0) {
	    					TimesStill = 0;
	    					 FrameNum= 0;	
	    			  }
	    			 
	    		 }

	    		 break;
	    		 
	    	} 
			
		

		
			
			g2D.drawImage(image, screenX, screenY, panel.TileSize, panel.TileSize,null);
			
			Worldcol++;
			
			
			if(Worldcol == panel.maxWorldCol) {
				
				Worldcol = 0;
				Worldrow++;
							}
		
	}
	
	
	

}}
