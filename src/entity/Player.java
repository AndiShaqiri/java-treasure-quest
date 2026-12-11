package entity;


import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.keyhandler;
import main.panel;
import main.Sound;


public class Player extends Entity {
	
	panel panel;
	keyhandler keyh;

	public final int ScreenX;
	public final int ScreenY;
	
	public int KeyNum = 0;
	int StandCounter = 0;
	int TimesStill = 0;
	int TimesStill2 = 0;
	int FrameNum = 0;

	
	
	public Player(panel panel,keyhandler keyh) {
		this.panel = panel;
		this.keyh = keyh;
		
		ScreenX = panel.screenWidth/2 - (panel.TileSize/2);
		ScreenY = panel.screenHeight/2- (panel.TileSize/2);
		
		SolidSpace = new Rectangle();
		SolidSpace.x = 8;
		SolidSpace.y = 16;
		 DefaultSolidSpaceX = SolidSpace.x;
		 DefaultSolidSpaceY = SolidSpace.y;
		SolidSpace.width = 34;
		SolidSpace.height = 34;
		
		
		
		setDefaultValues();
		SetImages();
	}
	
	public void setDefaultValues() {
		
		WorldX = panel.TileSize * 24;
		WorldY =panel.TileSize * 19;
		speed=4;
		Direction ="UpLeft";
		PreviusDirection ="UpLeft";
	
		
	}
	
	public void SetImages() {
		
		try {
			
			
			left1 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerLeft1.png"));
			left2 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerLeft2.png"));
			left3 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerLeft3.png"));
			left4 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerLeft4.png"));
			left5 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerLeft5.png"));
			
			downRight1 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerRight1.png"));
			downRight2 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerRight2.png"));
			downRight3 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerRight3.png"));
			downRight4 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerRight4.png"));
			downRight5 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerRight5.png"));
			
			downLeft1 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerLeft1.png"));
			downLeft2 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerLeft2.png"));
			downLeft3 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerLeft3.png"));
			downLeft4 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerLeft4.png"));
			downLeft5 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerLeft5.png"));
			
			
			right1 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerRight1.png"));
			right2 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerRight2.png"));
			right3 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerRight3.png"));
			right4 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerRight4.png"));
			right5 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerRight5.png"));
			
			upRight1 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerUp1.png"));
			upRight2 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerUp2.png"));
			upRight3 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerUp3.png"));
			upRight4 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerUp4.png"));
			upRight5 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerUp5.png"));
			
			upLeft1 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerUpLeft1.png"));
			upLeft2 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerUpLeft2.png"));
			upLeft3 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerUpLeft3.png"));
			upLeft4 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerUpLeft4.png"));
			upLeft5 = ImageIO.read(getClass().getResourceAsStream("/player/PlayerUpLeft5.png"));
			
			stillLeft = ImageIO.read(getClass().getResourceAsStream("/player/PlayerStillLeft.png"));
			stillRight = ImageIO.read(getClass().getResourceAsStream("/player/PlayerStillRight.png"));
			stillLeftUp = ImageIO.read(getClass().getResourceAsStream("/player/PLayerSitillLeftUp.png"));
			stillRightUp = ImageIO.read(getClass().getResourceAsStream("/player/PLayerSitillRightUp.png"));
			
			
			
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
	}

	
	
	public void update() {
		
		
		if (keyh.UpKey == true||keyh.DownKey== true||keyh.RightKey== true||keyh.LeftKey== true) {
			
			if (keyh.UpKey == true) {
				if (PreviusDirection == "Right"||PreviusDirection == "UpRight") {
					Direction ="UpRight";
					PreviusDirection = "UpRight";
					
				} 
				if (PreviusDirection == "Left"||PreviusDirection == "UpLeft") {
					Direction ="UpLeft";
					PreviusDirection = "UpLeft";
				}
				if (PreviusDirection == "DownLeft") {
					Direction ="UpLeft";
					PreviusDirection = "UpLeft";
				}
				if (PreviusDirection == "DownRight") {
					Direction ="UpRight";
					PreviusDirection = "UpRight";
				}
				
				
				
			}
			if(keyh.DownKey== true) {
				if (PreviusDirection == "Right"||PreviusDirection == "DownRight") {
					Direction ="DownRight";
					PreviusDirection = "DownRight";
				}
				if (PreviusDirection == "Left"||PreviusDirection == "DownLeft") {
					Direction ="DownLeft";
					PreviusDirection = "DownLeft";
				}
				if (PreviusDirection == "UpLeft") {
					Direction ="DownLeft";
					PreviusDirection = "DownLeft";
				}
				if (PreviusDirection == "UpRight") {
					Direction ="DownRight";
					PreviusDirection = "DownRight";
				}
			
				
			}
			if(keyh.RightKey== true) {
				Direction ="Right";
				PreviusDirection = "Right";
				
		
			}
			if(keyh.LeftKey== true) {
				Direction ="Left";
				PreviusDirection = "Left";
		
			}
			
			
			//Check Tile Collision
			collisionOn = false;
			panel.CoCh.checkCollision(this);
			
			//Check Tile Collision
			int objIndex = panel.CoCh.checkObjectsCollison(this, true);
			
			ObjectInteraction(objIndex);
			
			
			
			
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

			SpriteCounter++;
			if(SpriteCounter > 7) {
				if(SpriteNum == 1) {
					SpriteNum = 2;
				} else if(SpriteNum == 2) {
					SpriteNum = 3;
				} else if(SpriteNum == 3) {
					SpriteNum = 4;
				}else if(SpriteNum == 4) {
					SpriteNum = 5;
				}else if(SpriteNum == 5) {
					SpriteNum = 6;
				}else if(SpriteNum == 6) {
					SpriteNum = 7;
				}else if(SpriteNum == 7) {
					SpriteNum = 8;
				}else if(SpriteNum == 8) {
					SpriteNum = 1;
				}
				SpriteCounter = 0;
			}
				
		} else {
			Direction = "Still";
			FrameNum++;
		}
		
		
	}
	
	
	public void ObjectInteraction(int i) {
		
	
	
		
	     if (i != 999) {
	    	 
	    		String ObjectName = panel.obj[i].name;
	    	 
	    	 switch(ObjectName) {
	    	 case "Key": 
	    		 KeyNum++;
	    		 panel.obj[i]=null;
	    		 panel.ui.showMessage = "You got a Key!";
	    		 panel.ui.MessageOn = true;
	    		 
	    		 panel.PlaySE(Sound.Cue.KEY);
	    		 break;
	    	 case "Doors": 
	    		 if(KeyNum > 0) {
	    			 panel.obj[i]=null;
	    			 KeyNum--;
	    			 System.out.println("Keys" + KeyNum);
	    			 panel.PlaySE(Sound.Cue.DOOR);
	    			 panel.ui.showMessage = "Door Opened!";
		    		 panel.ui.MessageOn = true;
	    		 } else {
	    			 panel.ui.showMessage = "You need a key";
		    		 panel.ui.MessageOn = true;
	    		 }
	    		 break;
	    	 case "Speed Boots": 
	    		 speed = 6;
	    		 panel.obj[i]=null;
	    		 panel.PlaySE(Sound.Cue.BOOTS);
	    		 panel.ui.showMessage = "Speed Increased!!";
	    		 panel.ui.MessageOn = true;
	    		 break;
	    	 case "Treasure Chest": 
	    		 
	    	     panel.ui.GameEnd = true;
	    		 
	    	     panel.StopMusic();
	    	     panel.PlaySE(Sound.Cue.TREASURE);
	    	     
	    		 break;
	    		 }
	    	 
	     }
		
	}
	
	
    public void draw(Graphics2D g2D) {
    	
    	BufferedImage image = null;
    	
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
			image = right4;
		}
    	if(SpriteNum == 5) {
			image = right5;
		}
    	if(SpriteNum == 6) {
			image = right4;
		}
    	if(SpriteNum == 7) {
			image = right3;
		}
    	if(SpriteNum == 8) {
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
			image = left4;
		}
    	if(SpriteNum == 5) {
			image = left5;
		}
    	if(SpriteNum == 6) {
			image = left3;
		}
    	if(SpriteNum == 6) {
			image = left4;
		}
    	if(SpriteNum == 7) {
			image = left3;
		}
    	if(SpriteNum == 8) {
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
			image = upRight4;
		}
    	if(SpriteNum == 5) {
			image = upRight5;
		}
    	if(SpriteNum == 6) {
			image = upRight3;
		}
    	if(SpriteNum == 6) {
			image = upRight4;
		}
    	if(SpriteNum == 7) {
			image = upRight3;
		}
    	if(SpriteNum == 8) {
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
			image = upLeft4;
		}
    	if(SpriteNum == 5) {
			image = upLeft5;
		}
    	if(SpriteNum == 6) {
			image = upLeft3;
		}
    	if(SpriteNum == 6) {
			image = upLeft4;
		}
    	if(SpriteNum == 7) {
			image = upLeft3;
		}
    	if(SpriteNum == 8) {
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
			image = downRight4;
		}
    	if(SpriteNum == 5) {
			image = downRight5;
		}
    	if(SpriteNum == 6) {
			image = downRight3;
		}
    	if(SpriteNum == 6) {
			image = downRight4;
		}
    	if(SpriteNum == 7) {
			image = downRight3;
		}
    	if(SpriteNum == 8) {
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
    			image = downLeft4;
    		}
        	if(SpriteNum == 5) {
    			image = downLeft5;
    		}
        	if(SpriteNum == 6) {
    			image = downLeft3;
    		}
        	if(SpriteNum == 6) {
    			image = downLeft4;
    		}
        	if(SpriteNum == 7) {
    			image = downLeft3;
    		}
        	if(SpriteNum == 8) {
    			image = downLeft2;
    		}
    		break; 
    		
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
	
	g2D.drawImage(image, ScreenX, ScreenY, panel.TileSize , panel.TileSize ,null);
    	
    
    	
	}
	

}
