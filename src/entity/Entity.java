package entity;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Entity {
	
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
	
	
	public Rectangle SolidSpace ;
	public boolean collisionOn ;
	public int DefaultSolidSpaceX ;
	   public int DefaultSolidSpaceY ;
	
	int SpriteCounter = 0;

	int SpriteNum = 1;
	
	
	

}
