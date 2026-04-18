package FourthDay;

import javax.swing.JPanel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;

public class PanelExample{
	
	public static void main(String[] args) {
		
//		Panel --> It is a container that holds and organizes other components like : Button, Label, Text Field, Tables
		
//		without panels, Everything goes directly into the frame --> messy UI
		
//		Basic steps to add JPanel :-
		
//		1. Create Panel
//		2. Set Layout
//		3. Add Components
//		4. Add panel to frame 
		
		
//		JPanel panel = new JPanel(); // Create panel    Step 1
		
//		JButton btn = new JButton();
//		
//		panel.add(btn);				// Add Components   Step 3
				
				
				
				
//===============================================================================================================================
		
//		LayoutManagers  --> panel uses layout manager to arrange components.
		
//		1. FlowLayout     --> left to right
//		panel.setLayout(new FlowLayout());
		
		
//		2. BorderLayout	  --> 5 region : North, South, East, West, Center
//		panel.setLayout(new BorderLayout());
//		panel.add(new JButton("Top"),BorderLayout.NORTH);
		
//		panel.setLayout(new BorderLayout());
//		panel.add(new JButton("Bottom"),BorderLayout.SOUTH);
//		
//		panel.setLayout(new BorderLayout());
//		panel.add(new JButton("Right"),BorderLayout.EAST);
//		
//		panel.setLayout(new BorderLayout());
//		panel.add(new JButton("Left"),BorderLayout.WEST);
		
//		panel.setLayout(new BorderLayout());
//		panel.add(new JButton("Center"),BorderLayout.CENTER);
		
		
//		3. GridLayout     --> Rows & Column
//		panel.setLayout(new GridLayout(2,2));
		
		
//===================================================================================================================================
		
		
//		Styling JPanel  --> Change BackGround Color
		
//		panel.setBackground(Color.BLACK);
//		panel.setBackground(new Color(100,100,50));
//		
//		panel.setPreferredSize(new Dimension(500,100));
		
		
//======================================================================================================================================
		
//		Nested Panel --> We can put panels inside panels
				
		JPanel panel1 = new JPanel();
		panel1.setLayout(new BorderLayout());
		
		JButton topbtn = new JButton("Top");
		panel1.add(topbtn,BorderLayout.NORTH);
		
		
		JPanel panel2 = new JPanel();
		panel2.add(new JButton("Middle"));
		panel2.setBackground(Color.YELLOW);
		
		panel1.add(panel2,BorderLayout.CENTER);
		panel1.setBackground(Color.RED);
		
		JPanel panel3 = new JPanel();
		panel3.add(new JButton("Bottom"));
		panel3.setBackground(Color.blue);
		
		
		
		
		JFrame frame = new JFrame();
		frame.setLayout(new BorderLayout());
		frame.add(panel1,BorderLayout.CENTER);
		frame.add(panel3,BorderLayout.SOUTH);
		frame.setSize(450,450);
		frame.setResizable(false);
		frame.setTitle("Panel");
		frame.setLocation(700,50);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		try {
			Thread.sleep(10000);
			frame.setVisible(false);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
}