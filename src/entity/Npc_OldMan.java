package entity;

import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;

import main.panel;

public class Npc_OldMan extends Entity {

	public Npc_OldMan(panel panel) {
		
		super(panel);
		
		getImages();
		
		Direction = "Left";
		PreviusDirection = "Left";
		
		speed = 1;
		
		
	}
	
	public void getImages() {
	
		try {
			left1 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManLeft_Npc1.png"));
			left2 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManLeft_Npc2.png"));
			left3 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManLeft_Npc3.png"));
			
			
			downRight1 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManRight_Npc1.png"));
			downRight2 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManRight_Npc2.png"));
			downRight3 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManRight_Npc3.png"));
			
			downLeft1 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManLeft_Npc1.png"));
			downLeft2 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManLeft_Npc2.png"));
			downLeft3 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManLeft_Npc3.png"));
			
			
			
			right1 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManRight_Npc1.png"));
			right2 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManRight_Npc2.png"));
			right3 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManRight_Npc3.png"));
			
			upRight1 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManUpRight_Npc1.png"));
			upRight2 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManUpRight_Npc2.png"));
			upRight3 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManUpRight_Npc3.png"));

			
			upLeft1 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManUpLeft_Npc1.png"));
			upLeft2 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManUpLeft_Npc2.png"));
			upLeft3 = ImageIO.read(getClass().getResourceAsStream("/npc/OldManUpLeft_Npc3.png"));

			
			stillLeft = ImageIO.read(getClass().getResourceAsStream("/npc/OldManStillLeft.png"));
			stillRight = ImageIO.read(getClass().getResourceAsStream("/npc/OldManStillRight.png"));
			stillLeftUp = ImageIO.read(getClass().getResourceAsStream("/npc/OldManStillLeftUp.png"));
			stillRightUp = ImageIO.read(getClass().getResourceAsStream("/npc/OldManStillRightUp.png"));
			
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
		
			
		}
	
	public void setAction() {
		
	 timesMovesNpc++;
			
			if(timesMovesNpc == 120) {
				
				Random random = new Random();
				int i = random.nextInt(100)+1;
				
				if(i<=25) {	
					
					
					
					if(PreviusDirection == "DownLeft" || PreviusDirection == "Left") {	
						Direction = "DownLeft";
						PreviusDirection = "DownLeft";
					} else if(PreviusDirection == "DownRight" || PreviusDirection == "Right") {
						Direction = "DownRight";
						PreviusDirection = "DownRight";
					}
								
				} else if(i>25 && i<=50) {
					

					
					if(PreviusDirection == "UpLeft" || PreviusDirection == "Left") {
						Direction = "UpLeft";
						PreviusDirection = "UpLeft";
					}else if(PreviusDirection == "UpRight" || PreviusDirection == "Right") {
						Direction = "UpRight";
						PreviusDirection = "UpRight";
					}
					
				} else if(i>50 && i<=75) {
					

					
					Direction = "Right";
					PreviusDirection = "Right";
					
				} else if(i>75 && i<=100) {
					

					
					Direction = "Left";
					PreviusDirection = "Left";
					
				}	
				timesMovesNpc = 0;
			}
	}
	
	
}
