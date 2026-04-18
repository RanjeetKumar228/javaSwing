package ThirdDay;

import javax.swing.JLabel;
import javax.swing.border.Border;
import javax.swing.JFrame;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;

public class labelExample{
	public static void main(String[] args){
		 
//		 JLabel  --> A GUI for display area for string of text, an image,  or both
		
	  ImageIcon img = new ImageIcon("src/SecondDay/javaLogo.jpg");
	  Border border = BorderFactory.createLineBorder(Color.green, 3);

	  JLabel label = new JLabel();  // create label
	
	  label.setText("Hello I Ranjeet");
	  label.setIcon(img);
//	  label.setBounds(200,50,450,150);
	  label.setHorizontalTextPosition(JLabel.CENTER);   // set text LEFT, CENTER, RIGHT or imageIcon
	  label.setVerticalTextPosition(JLabel.TOP);        // set TOP , CENTER, BOTTOM of ImageICon
	  label.setForeground(Color.cyan);					// set text color
	  label.setFont(new Font("MV Boli",Font.PLAIN,50)); // set font
	  label.setIconTextGap(70);						    // set gap between image and text
	  label.setBackground(Color.BLACK);					// set Background Color
	  label.setOpaque(true);     						// Display background color
	  label.setBorder(border);							
	  label.setHorizontalAlignment(JLabel.CENTER);		// set horizontal position of icon+text within label
	  label.setVerticalAlignment(JLabel.CENTER);		// set vertical position of icon+text within label


	  
	  JFrame frame = new JFrame();
	  frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	  frame.setTitle("Java Label");
//	  frame.setLayout(null);
	  frame.setLocation(450, 150);
//	  frame.setSize(500, 500);
	  frame.setVisible(true);
	  
	  frame.pack();
	  frame.add(label);
		  
	}
}