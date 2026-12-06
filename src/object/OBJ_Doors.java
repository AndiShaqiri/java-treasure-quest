package object;

import java.io.IOException;

import javax.imageio.ImageIO;

public class OBJ_Doors extends SuperObject{
	
public OBJ_Doors() {
		
		name = "Doors";
          try {
        	  
			Image = ImageIO.read(getClass().getResourceAsStream("/objects/Doors.png"));
			
		} catch (IOException e) {
			e.printStackTrace();
		}
          
          Collision =true;
          
	}
}
