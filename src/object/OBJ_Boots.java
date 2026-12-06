package object;

import java.io.IOException;

import javax.imageio.ImageIO;

public class OBJ_Boots extends SuperObject {

public OBJ_Boots() {
		
		name = "Speed Boots";
          try {
        	  
			Image = ImageIO.read(getClass().getResourceAsStream("/objects/Boot.png"));
			
		} catch (IOException e) {
			e.printStackTrace();
		}
          
          
          
	}
	
	
}
