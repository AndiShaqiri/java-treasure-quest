package main;

import entity.Entity;
import entity.Player;

public class CollisionChecker {
	
	panel panel;
	Entity entity;

	public  CollisionChecker(panel panel) {
		
		this.panel = panel;
		
	}
	
	public void checkTile(Entity entity) {
		
		this.entity = entity;
		
		int tilenum1 , tilenum2;
	  
		
		int EntityLeftWorldX = entity.WorldX  + entity.SolidSpace.x;
		int EntityRightWorldX = entity.WorldX  + entity.SolidSpace.x + entity.SolidSpace.width;
		
		int EntityTopWorldY = entity.WorldY  + entity.SolidSpace.y;
		int EntityBottomWorldY = entity.WorldY  + entity.SolidSpace.y + entity.SolidSpace.height;
		
		
		int EntityRightCol = (EntityRightWorldX )/panel.TileSize;
		int EntityLeftCol = (EntityLeftWorldX )/panel.TileSize;
		
		int EntityTopRow = (EntityTopWorldY )/panel.TileSize;
		int EntityBottomRow = (EntityBottomWorldY )/panel.TileSize;
	
		switch (entity.Direction) {
		case "UpLeft": 
			EntityTopRow = (EntityTopWorldY - entity.speed)/panel.TileSize; 
			tilenum1 = panel.tileM.mapData[EntityRightCol][EntityTopRow];
			tilenum2 = panel.tileM.mapData[EntityLeftCol][EntityTopRow];
			if(panel.tileM.tile[tilenum1].collision == true || panel.tileM.tile[tilenum2].collision == true) {
				entity.collisionOn = true;
			}
			
			
			break;
			
		case "UpRight": 
			EntityTopRow = (EntityTopWorldY - entity.speed)/panel.TileSize; 
			tilenum1 = panel.tileM.mapData[EntityRightCol][EntityTopRow];
			tilenum2 = panel.tileM.mapData[EntityLeftCol][EntityTopRow];
			if(panel.tileM.tile[tilenum1].collision == true || panel.tileM.tile[tilenum2].collision == true) {
				entity.collisionOn = true;
			}
			
			
			break;
			
		case "DownLeft": 
			EntityBottomRow = (EntityBottomWorldY + entity.speed)/panel.TileSize; 
			tilenum1 = panel.tileM.mapData[EntityRightCol][EntityBottomRow];
			tilenum2 = panel.tileM.mapData[EntityLeftCol][EntityBottomRow];
			if(panel.tileM.tile[tilenum1].collision == true || panel.tileM.tile[tilenum2].collision == true) {
				entity.collisionOn = true;
			}
			break;
			
		case "DownRight": 
			EntityBottomRow = (EntityBottomWorldY + entity.speed)/panel.TileSize; 
			tilenum1 = panel.tileM.mapData[EntityRightCol][EntityBottomRow];
			tilenum2 = panel.tileM.mapData[EntityLeftCol][EntityBottomRow];
			if(panel.tileM.tile[tilenum1].collision == true || panel.tileM.tile[tilenum2].collision == true) {
				entity.collisionOn = true;
			}
			break;
			
		case "Right": 
			EntityRightCol = (EntityRightWorldX + entity.speed)/panel.TileSize;
			tilenum1 = panel.tileM.mapData[EntityRightCol][EntityTopRow];
			tilenum2 = panel.tileM.mapData[EntityRightCol][EntityBottomRow];
			if(panel.tileM.tile[tilenum1].collision == true || panel.tileM.tile[tilenum2].collision == true) {
				entity.collisionOn = true;
			}
			break;
		case "Left": 
			EntityLeftCol = (EntityLeftWorldX - entity.speed)/panel.TileSize;
			tilenum1 = panel.tileM.mapData[EntityLeftCol][EntityTopRow];
			tilenum2 = panel.tileM.mapData[EntityLeftCol][EntityBottomRow];
			if(panel.tileM.tile[tilenum1].collision == true || panel.tileM.tile[tilenum2].collision == true) {
				entity.collisionOn = true;
			}
			break;
		}
		
	}
	
	
	public int checkEntity(Entity player,Entity[] target) {
		
		int index = 999;
		
		for(int i=0 ; i < target.length;i++) {
			 
			if(target[i] != null) {
			
			//Get Player Solid Space
		    player.SolidSpace.x = player.WorldX  +player.SolidSpace.x;
		    player.SolidSpace.y =player.WorldY  + player.SolidSpace.y ;
			
			//Get Object Solid Space
		   target[i].SolidSpace.x = target[i].WorldX  + target[i].SolidSpace.x;
		    target[i].SolidSpace.y = target[i].WorldY  + target[i].SolidSpace.y;
		    
		    switch(panel.player.Direction) {
		    case "UpLeft":
		    	player.SolidSpace.y -= player.speed;
		    	
		    	 if(player.SolidSpace.intersects(target[i].SolidSpace)) {
		    	
		    			player.collisionOn = true;
		    			index = i;
		    		 
		    	 }
		    	
		    	break;
		    case "DownLeft":
		    	player.SolidSpace.y += player.speed;		    	
		    	 if(player.SolidSpace.intersects(target[i].SolidSpace)) {
		    		
			    			player.collisionOn = true;
			    			index = i; 
		    	 }
		    	
		    	break;
		    case "UpRight":
		    	player.SolidSpace.y -= player.speed;		    	
		    	 if(player.SolidSpace.intersects(target[i].SolidSpace)) {
		    		 
			    			player.collisionOn = true;
			    			index = i;		 
		    	 }
		    	
		    	break;
		    case "DownRight":
		    	player.SolidSpace.y += player.speed;		    	
		    	 if(player.SolidSpace.intersects(target[i].SolidSpace)) {
		    		 
			    			player.collisionOn = true;
			    			index = i;	 
		    	 }
		    	
		    	break;
		    case "Left":
		    	player.SolidSpace.x -= player.speed;		    	
		    	 if(player.SolidSpace.intersects(target[i].SolidSpace)) {
		    		 
			    			player.collisionOn = true;
			    			index = i;
		    	 }
		    case "Right":
		    	player.SolidSpace.x += player.speed;		    	
		    	 if(player.SolidSpace.intersects(target[i].SolidSpace)) {
		    		 
			    			player.collisionOn = true;
			    			index = i; 
		    	 }
		    	
		    	break;

		    }
		    player.SolidSpace.y = player.DefaultSolidSpaceY;
		    player.SolidSpace.x = player.DefaultSolidSpaceX;
		    
		  target[i].SolidSpace.x = target[i].DefaultSolidSpaceX;
		   target[i].SolidSpace.y =target[i].DefaultSolidSpaceX;
			
		}}
		
		return index;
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





	
	public void checkPlayer(Entity entity) {
		
		//Get Entity Solid Space
	    entity.SolidSpace.x = entity.WorldX  +entity.SolidSpace.x;
	    entity.SolidSpace.y =entity.WorldY  + entity.SolidSpace.y ;
		
		//Get Player Solid Space
	    panel.player.SolidSpace.x = panel.player.WorldX  + panel.player.SolidSpace.x;
	    panel.player.SolidSpace.y = panel.player.WorldY  + panel.player.SolidSpace.y;
	    
	    switch(entity.Direction) {
	    case "UpLeft":

	    	entity.SolidSpace.y -= entity.speed;
	    	
	    	 if(entity.SolidSpace.intersects(panel.player.SolidSpace)) {
	    		 
	    		
	    			entity.collisionOn = true;
	    		
	    		
	    		 
	    	 }
	    	
	    	break;
	    case "DownLeft":

	    	entity.SolidSpace.y += entity.speed;		    	
	    	 if(entity.SolidSpace.intersects(panel.player.SolidSpace)) {
	    		
		    			entity.collisionOn = true;
		    	
	    	 }
	    	
	    	break;
	    case "UpRight":

	    	entity.SolidSpace.y -= entity.speed;		    	
	    	 if(entity.SolidSpace.intersects(panel.player.SolidSpace)) {
	    		
		    			entity.collisionOn = true;
		    		
		    		 
	    	 }
	    	
	    	break;
	    case "DownRight":

	    	entity.SolidSpace.y += entity.speed;		    	
	    	 if(entity.SolidSpace.intersects(panel.player.SolidSpace)) {
	    	
		    			entity.collisionOn = true;
		    		
		    		    		 
	    	 }
	    	
	    	break;
	    case "Left":

	    	entity.SolidSpace.x -= entity.speed;		    	
	    	 if(entity.SolidSpace.intersects(panel.player.SolidSpace)) {
	    		
		    			entity.collisionOn = true;
		    		
		    		   		 
	    	 }
	    case "Right":

	    	entity.SolidSpace.x += entity.speed;		    	
	    	 if(entity.SolidSpace.intersects(panel.player.SolidSpace)) {

		    			entity.collisionOn = true;
		    		    		 
	    	 }
	    	
	    	break;

	    }
	    entity.SolidSpace.y = entity.DefaultSolidSpaceY;
	    entity.SolidSpace.x = entity.DefaultSolidSpaceX;
	    
	    panel.player.SolidSpace.x = panel.player.DefaultSolidSpaceX;
	    panel.player.SolidSpace.y = panel.player.DefaultSolidSpaceX;
		
	}
	
	
	
}
