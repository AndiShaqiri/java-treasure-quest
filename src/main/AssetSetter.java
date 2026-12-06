package main;

import entity.Npc_OldMan;

public class AssetSetter {

	panel panel;
	
	public AssetSetter(panel panel) {
		
		this.panel = panel;	
		
	
	}
	
	public void setObjects() {
		

		
	}
    public void setNpcs() {
    	
		
          panel.Npc[0] = new Npc_OldMan(panel);
          panel.Npc[0].WorldX =panel.TileSize * 24;
          panel.Npc[0].WorldY = panel.TileSize * 16;
          
        			
	}
	
	
	
}
