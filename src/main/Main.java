package main;

import javax.swing.JFrame;

public class Main {
public static void main(String[] args) {
		

	
		JFrame window = new JFrame();
		panel panel = new panel();
		
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setTitle("A 2d Game");
		window.setResizable(false);
		window.setVisible(true);
	
		
	
		window.add(panel);
		
		window.pack();
		
		window.setLocationRelativeTo(null);
		
		
		panel.SetUpGame();
	
		
		panel.StartGameThread();
	}
}
