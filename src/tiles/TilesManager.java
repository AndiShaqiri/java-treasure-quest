package tiles;

import java.awt.Graphics;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;

import main.panel;

public class TilesManager {

	panel panel;
	
	public Tile[] tile ;
	
	public int mapData[][];
	
	
	

	
	public TilesManager(panel panel) {
		this.panel = panel;
		
		 tile = new Tile[40];
		
		 mapData = new int[panel.maxWorldCol][panel.maxWorldRow];
		 
	
		
		 ImageGetter(); 
		 loadMap("/maps/WorldMap0.02.txt");
		
     
		}
	
	
	
	
	public void ImageGetter() {
		
		
		try {
			tile[0]= new Tile();
			tile[0].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/Grass1.png"));
			
			
			tile[1]= new Tile();
			tile[1].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/Grass2.png"));
		
			
			tile[2]= new Tile();
			tile[2].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/Tree3.png"));	
			tile[2].collision = true;
			
			tile[3]= new Tile();
			tile[3].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/Tree2.png"));	
			tile[3].collision = true;
			
			tile[4]= new Tile();
			tile[4].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/Tree1.png"));
			tile[4].collision = true;
			
			tile[5]= new Tile();
			tile[5].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/Water.png"));	
			tile[5].collision = true;
			
			tile[6]= new Tile();
			tile[6].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/Water2.png"));	
			tile[6].collision = true;

			tile[7]= new Tile();
			tile[7].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/Dirt.png"));	
			
			tile[8]= new Tile();
			tile[8].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/Bricks.png"));	
			tile[8].collision = true;
			
			tile[9]= new Tile();
			tile[9].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/WaterDown.png"));	
			tile[9].collision = true;
			
			tile[10]= new Tile();
			tile[10].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/WaterDownLeft.png"));	
			tile[10].collision = true;
			
			tile[11]= new Tile();
			tile[11].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/WaterDownRight.png"));	
			tile[11].collision = true;
			
			tile[12]= new Tile();
			tile[12].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/WaterLeft.png"));	
			tile[12].collision = true;
			
			tile[13]= new Tile();
			tile[13].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/WaterRight.png"));	
			tile[13].collision = true;
			
			tile[14]= new Tile();
			tile[14].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/WaterUp.png"));	
			tile[14].collision = true;
			
			tile[15]= new Tile();
			tile[15].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/WaterUpLeft.png"));	
			tile[15].collision = true;
			
			tile[16]= new Tile();
			tile[16].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/WaterUpRight.png"));	
			tile[16].collision = true;
			
			tile[17]= new Tile();
			tile[17].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/Path.png"));	
			
			tile[18]= new Tile();
			tile[18].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/PathDown.png"));	
			
			tile[19]= new Tile();
			tile[19].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/PathDownRight.png"));	

			tile[20]= new Tile();
			tile[20].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/PathDownLeft.png"));	

			tile[21]= new Tile();
			tile[21].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/PathLeft.png"));	

			tile[22]= new Tile();
			tile[22].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/PathRight.png"));	

			tile[23]= new Tile();
			tile[23].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/PathUp.png"));	

			tile[24]= new Tile();
			tile[24].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/PathUpLeft.png"));	

			tile[25]= new Tile();
			tile[25].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/PathUpRight.png"));
			
			tile[26]= new Tile();
			tile[26].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/IslandDownLeft.png"));
			tile[26].collision = true;
			
			tile[27]= new Tile();
			tile[27].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/IslandDownRight.png"));
			tile[27].collision = true;
			
			tile[28]= new Tile();
			tile[28].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/IslandUpLeft.png"));
			tile[28].collision = true;
			
			tile[29]= new Tile();
			tile[29].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/IslandUpRight.png"));
			tile[26].collision = true;
			
			tile[30]= new Tile();
			tile[30].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/GrassAngleDownLeft.png"));
			
			tile[31]= new Tile();
			tile[31].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/GrassAngleDownRight.png"));
			
			tile[32]= new Tile();
			tile[32].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/GrassAngleUpLeft.png"));
			
			tile[33]= new Tile();
			tile[33].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/GrassAngleUpRight.png"));
			
			tile[34]= new Tile();
			tile[34].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/LittleGrassPathDownLeft.png"));
			
			tile[35]= new Tile();
			tile[35].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/LittleGrassPathDownRight.png"));
			
			tile[36]= new Tile();
			tile[36].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/LittleGrassPathUpLeft..png"));
			
			tile[37]= new Tile();
			tile[37].Image = ImageIO.read(getClass().getResourceAsStream("/tiles/LittleGrassPathUpRight..png"));
			

			
			

			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
public void loadMap(String loadMap) {
		
		
		try {
		
			InputStream Is = getClass().getResourceAsStream(loadMap);
			BufferedReader br = new BufferedReader(new InputStreamReader(Is));
			
			int col = 0;
			int row = 0;
			
			while (col < panel.maxWorldCol && row < panel.maxWorldRow) {
				
				
				
				String line = br.readLine();
				
				while (col< panel.maxWorldCol) {
					
                    String SplitLine[] = line.split(" ");
					
					int num = Integer.parseInt(SplitLine[col]);
					
					mapData[col][row]= num;
					
				col++;
				
				}
				
				if (col == panel.maxWorldCol) {
					col = 0;
					row++;		
				
			  }	
			}
			br.close();
		} catch(Exception e) {
			
		}
	
	}
	
	public void draw(Graphics g2D) {
		
		int Worldcol = 0;
		int Worldrow = 0;
		
		
		while (Worldcol < panel.maxWorldCol && Worldrow < panel.maxWorldRow) {
			
			int DataNum = mapData[Worldcol][Worldrow];
			
			int worldX = Worldcol * panel.TileSize;
			int worldY = Worldrow * panel.TileSize;
			int screenX = worldX - panel.player.WorldX + panel.player.ScreenX ;
			int screenY = worldY - panel.player.WorldY + panel.player.ScreenY ;
			
			g2D.drawImage(tile[DataNum].Image, screenX, screenY, panel.TileSize, panel.TileSize,null);
			
			Worldcol++;
			
			
			if(Worldcol == panel.maxWorldCol) {
				
				Worldcol = 0;
				Worldrow++;
							}
			
		}
		
		

		
		
	}
	
	
}
