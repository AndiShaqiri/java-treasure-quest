package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import entity.Entity;
import entity.Player;
import object.SuperObject;
import tiles.TilesManager;

public class panel extends JPanel implements Runnable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	//Screen Settings
	final int OriginalTileSize = 16;  //16x16 tile
	final int scale = 3;
	
	public final int TileSize = OriginalTileSize * scale;
	
	public final int maxScreenCol = 16;
	public final int maxScreenRow = 12;
	
	public final int screenWidth = TileSize * maxScreenCol;
	public final int screenHeight = TileSize * maxScreenRow;
	
	int fps = 60; //FPS
	
	//World Settings 
	public final int maxWorldCol = 50;
	public final int maxWorldRow = 50;
	
	//Game State
	public int GameState;
	public int GamePlaying = 1;
	public int GameStoped = 2;
	public int GameDialog = 3;
	
	
	
	
	public TilesManager tileM = new TilesManager(this);
	keyhandler keyh = new keyhandler(this);
	
	public AssetSetter aSet = new AssetSetter(this);
	public CollisionChecker CoCh = new CollisionChecker(this);
	
	Sound se = new Sound();
	Sound music = new Sound();
	
	public UI ui = new UI(this);
	
	
	//Thread
	Thread GameThread;
	
	
	//Player,Npcs and Objects
	public Player player = new Player(this,keyh);
	public SuperObject obj[] = new SuperObject[10];
	public Entity Npc[]= new Entity[10];
	
	
	
	
	public panel() {
		
		//PANEL INFO
		this.setPreferredSize(new Dimension(screenWidth, screenHeight));
		this.setBackground(Color.WHITE);
		this.setDoubleBuffered(true);
		this.addKeyListener(keyh);
		this.setFocusable(true);
		
		
	}
	
	//SetUp game
	public void SetUpGame() {
		
	   aSet.setObjects();

	   PlayMusic(0);
	   
	   aSet.setNpcs();
	   
	   GameState = GamePlaying;
		
	}
	
	
	//StartingThread
	public void StartGameThread() {
		
	    GameThread = new Thread(this);
		GameThread.start();
	}

	
	
	
	
	
	//THREAD START
	public void run() {
		
			double interval = 1000000000/fps;
			long StartTime = System.nanoTime();
			double delta = 0;
			long CurrentTime;
			
	
		
		while(GameThread != null) {
			
			CurrentTime = System.nanoTime();
			
			delta +=  (CurrentTime - StartTime) / interval;

			StartTime = CurrentTime;
			
			
			
			if(delta >= 1) {
				
				//UPDATE THE INFORMATION
				update();	
				
				//DRAW WITH THE UPDATED INFO
				repaint();
				
				
				delta--;
			
			}
			
		
			}
		
		
	}
	
	
	//UPDATE METHOD
	public void update() {
		
		if(GameState == GamePlaying) {
			player.update();
			
			for(int i = 0; i < 10;i++) {
				if(Npc[i]!= null) {
					Npc[i].update();
				}
			}
			
		} else {

			//Nothing...
		}
		
		
		
	}
	
	
	//DRAW METHOD
	public void paintComponent(Graphics g) {
		
		super.paintComponent(g);
		
		Graphics2D g2D= (Graphics2D) g;
		
		
		//Tile Draw
		tileM.draw(g2D);
		
		
		//Objects Draw
		for(int i = 0; i< 10; i++) {
			if (obj[i] != null) {
				obj[i].draw(g2D , this);
			}
			
		}
	
		// Player draw
		player.draw(g2D);
		
		
		for(int i = 0; i < 10 ; i++) {
			if (Npc[i] != null) {
				
				Npc[i].draw(g2D);			
				}
		}
		
		
		
		//Draw UI
		ui.draw(g2D);
		
		g2D.dispose();
		
	}
	
	public void PlayMusic(int i) {
		
		music.setFiles(i);
       music.SoundPlay();
       music.SoundLoop();
		
	}
	
   public void StopMusic() {
		
		music.SoundEnd();
		
	}
   public void PlaySE(int i) {
	
	   se.setFiles(i);
	   se.SoundPlay();
	
    }

}


	