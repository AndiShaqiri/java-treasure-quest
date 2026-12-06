package main;

import entity.Entity;
import entity.Player;

public class CollisionChecker {
	
	panel panel;
	Player player;

	public  CollisionChecker(panel panel) {
		
		this.panel = panel;
		
	}
	
	public void checkCollision(Player player) {
		
		this.player = player;
		
		int tilenum1 , tilenum2;
	  
		
		int EntityLeftWorldX = player.WorldX  + player.SolidSpace.x;
		int EntityRightWorldX = player.WorldX  + player.SolidSpace.x + player.SolidSpace.width;
		
		int EntityTopWorldY = player.WorldY  + player.SolidSpace.y;
		int EntityBottomWorldY = player.WorldY  + player.SolidSpace.y + player.SolidSpace.height;
		
		
		int EntityRightCol = (EntityRightWorldX )/panel.TileSize;
		int EntityLeftCol = (EntityLeftWorldX )/panel.TileSize;
		
		int EntityTopRow = (EntityTopWorldY )/panel.TileSize;
		int EntityBottomRow = (EntityBottomWorldY )/panel.TileSize;
	
		switch (player.Direction) {
		case "UpLeft": 
			EntityTopRow = (EntityTopWorldY - player.speed)/panel.TileSize; 
			tilenum1 = panel.tileM.mapData[EntityRightCol][EntityTopRow];
			tilenum2 = panel.tileM.mapData[EntityLeftCol][EntityTopRow];
			if(panel.tileM.tile[tilenum1].collision == true || panel.tileM.tile[tilenum2].collision == true) {
				player.collisionOn = true;
			}
			
			
			break;
			
		case "UpRight": 
			EntityTopRow = (EntityTopWorldY - player.speed)/panel.TileSize; 
			tilenum1 = panel.tileM.mapData[EntityRightCol][EntityTopRow];
			tilenum2 = panel.tileM.mapData[EntityLeftCol][EntityTopRow];
			if(panel.tileM.tile[tilenum1].collision == true || panel.tileM.tile[tilenum2].collision == true) {
				player.collisionOn = true;
			}
			
			
			break;
			
		case "DownLeft": 
			EntityBottomRow = (EntityBottomWorldY - player.speed)/panel.TileSize; 
			tilenum1 = panel.tileM.mapData[EntityRightCol][EntityBottomRow];
			tilenum2 = panel.tileM.mapData[EntityLeftCol][EntityBottomRow];
			if(panel.tileM.tile[tilenum1].collision == true || panel.tileM.tile[tilenum2].collision == true) {
				player.collisionOn = true;
			}
			break;
			
		case "DownRight": 
			EntityBottomRow = (EntityBottomWorldY - player.speed)/panel.TileSize; 
			tilenum1 = panel.tileM.mapData[EntityRightCol][EntityBottomRow];
			tilenum2 = panel.tileM.mapData[EntityLeftCol][EntityBottomRow];
			if(panel.tileM.tile[tilenum1].collision == true || panel.tileM.tile[tilenum2].collision == true) {
				player.collisionOn = true;
			}
			break;
			
		case "Right": 
			EntityRightCol = (EntityRightWorldX - player.speed)/panel.TileSize;
			tilenum1 = panel.tileM.mapData[EntityRightCol][EntityTopRow];
			tilenum2 = panel.tileM.mapData[EntityRightCol][EntityBottomRow];
			if(panel.tileM.tile[tilenum1].collision == true || panel.tileM.tile[tilenum2].collision == true) {
				player.collisionOn = true;
			}
			break;
		case "Left": 
			EntityLeftCol = (EntityLeftWorldX - player.speed)/panel.TileSize;
			tilenum1 = panel.tileM.mapData[EntityLeftCol][EntityTopRow];
			tilenum2 = panel.tileM.mapData[EntityLeftCol][EntityBottomRow];
			if(panel.tileM.tile[tilenum1].collision == true || panel.tileM.tile[tilenum2].collision == true) {
				player.collisionOn = true;
			}
			break;
		}
		
	}
	
	
	public int checkObjectsCollison(Entity player,Boolean Player) {
		
		int index = 999;
		
		for(int i=0 ; i < panel.obj.length;i++) {
			 
			if(panel.obj[i] != null) {
			
			//Get Player Solid Space
		    player.SolidSpace.x = player.WorldX  +player.SolidSpace.x;
		    player.SolidSpace.y =player.WorldY  + player.SolidSpace.y ;
			
			//Get Object Solid Space
		    panel. obj[i].SolidSpace.x = panel.obj[i].WorldX  + panel.obj[i].SolidSpace.x;
		    panel.obj[i].SolidSpace.y = panel.obj[i].WorldY  + panel.obj[i].SolidSpace.y;
		    
		    switch(panel.player.Direction) {
		    case "UpLeft":
		    	player.SolidSpace.y -= player.speed;
		    	
		    	 if(player.SolidSpace.intersects(panel.obj[i].SolidSpace)) {
		    		if(panel.obj[i].Collision== true) {
		    			player.collisionOn = true;
		    		}
		    		if(Player == true) {
		    			index = i;
		    		}
		    		 
		    	 }
		    	
		    	break;
		    case "DownLeft":
		    	player.SolidSpace.y += player.speed;		    	
		    	 if(player.SolidSpace.intersects(panel.obj[i].SolidSpace)) {
		    		 if(panel.obj[i].Collision== true) {
			    			player.collisionOn = true;
			    		}
			    		if(Player == true) {
			    			index = i;
			    		}		    		 
		    	 }
		    	
		    	break;
		    case "UpRight":
		    	player.SolidSpace.y -= player.speed;		    	
		    	 if(player.SolidSpace.intersects(panel.obj[i].SolidSpace)) {
		    		 if(panel.obj[i].Collision== true) {
			    			player.collisionOn = true;
			    		}
			    		if(Player == true) {
			    			index = i;
			    		}		    		 
		    	 }
		    	
		    	break;
		    case "DownRight":
		    	player.SolidSpace.y += player.speed;		    	
		    	 if(player.SolidSpace.intersects(panel.obj[i].SolidSpace)) {
		    		 if(panel.obj[i].Collision== true) {
			    			player.collisionOn = true;
			    		}
			    		if(Player == true) {
			    			index = i;
			    		}		    		 
		    	 }
		    	
		    	break;
		    case "Left":
		    	player.SolidSpace.x -= player.speed;		    	
		    	 if(player.SolidSpace.intersects(panel.obj[i].SolidSpace)) {
		    		 if(panel.obj[i].Collision== true) {
			    			player.collisionOn = true;
			    		}
			    		if(Player == true) {
			    			index = i;
			    		}		    		 
		    	 }
		    case "Right":
		    	player.SolidSpace.x += player.speed;		    	
		    	 if(player.SolidSpace.intersects(panel.obj[i].SolidSpace)) {
		    		 if(panel.obj[i].Collision== true) {
			    			player.collisionOn = true;
			    		}
			    		if(Player == true) {
			    			index = i;
			    		}		    		 
		    	 }
		    	
		    	break;

		    }
		    player.SolidSpace.y = player.DefaultSolidSpaceY;
		    player.SolidSpace.x = player.DefaultSolidSpaceX;
		    
		    panel. obj[i].SolidSpace.x = panel.obj[i].DefaultSolidSpaceX;
		    panel.obj[i].SolidSpace.y = panel.obj[i].DefaultSolidSpaceX;
			
		}}
		
		return index;
	}
	
}
