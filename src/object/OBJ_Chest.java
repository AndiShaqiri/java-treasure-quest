package object;

import java.io.IOException;

import javax.imageio.ImageIO;

public class OBJ_Chest extends SuperObject {

public OBJ_Chest() {
		
		name = "Treasure Chest";
          try {
        	  
			Image = ImageIO.read(getClass().getResourceAsStream("/objects/Chest.png"));
			
		} catch (IOException e) {
			e.printStackTrace();
		}
          
          
          
	}
	
}
