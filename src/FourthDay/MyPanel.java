package FourthDay;

import java.awt.Graphics;

import javax.swing.JPanel;

public class MyPanel extends JPanel{

	protected void paintComponent(Graphics g){
		super.paintComponent(g);
		g.drawString("Hello Ranjeet", 50, 50);
	}
	
	public static void main(String[] args){
		new MyPanel();
		
	}
}


// It is used for Drawing , Games, Custom UI