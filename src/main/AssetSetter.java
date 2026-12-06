package main;

import object.OBJ_Boots;
import object.OBJ_Chest;
import object.OBJ_Doors;
import object.OBJ_Key;

public class AssetSetter {

	panel panel;
	
	public AssetSetter(panel panel) {
		
		this.panel = panel;		
	}
	
	public void setObjects() {
		
		panel.obj[0] = new OBJ_Key();
		panel.obj[0].WorldX = 22 * panel.TileSize;
		panel.obj[0].WorldY = 13 * panel.TileSize;
		
		panel.obj[2] = new OBJ_Key();
		panel.obj[2].WorldX = 18 * panel.TileSize;
		panel.obj[2].WorldY = 29 * panel.TileSize;
		
		
		
		panel.obj[1] = new OBJ_Doors();
		panel.obj[1].WorldX = 30 * panel.TileSize;
		panel.obj[1].WorldY = 34 * panel.TileSize;
		
		panel.obj[3] = new OBJ_Doors();
		panel.obj[3].WorldX = 32 * panel.TileSize;
		panel.obj[3].WorldY = 34 * panel.TileSize;
		
		panel.obj[4] = new OBJ_Chest();
		panel.obj[4].WorldX = 37 * panel.TileSize;
		panel.obj[4].WorldY = 34 * panel.TileSize;
		
		panel.obj[5] = new OBJ_Boots();
		panel.obj[5].WorldX = 38 * panel.TileSize;
		panel.obj[5].WorldY = 9 * panel.TileSize;
		
		
	}
	
	
	
}
