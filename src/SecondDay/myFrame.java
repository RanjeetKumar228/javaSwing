package SecondDay;

import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class myFrame extends JFrame{
	
	myFrame(){
				this.setTitle("JFame tittle goes here");
				this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				this.setSize(500,540);       // Define sizes--> x-dimension
				this.getContentPane().setBackground(new Color(1045788)); // set background
				this.setResizable(false);    // fix size
				this.setVisible(true);       // For visibility
				
				ImageIcon image = new ImageIcon("src/SecondDay/javaLogo.jpg"); //Create image
				this.setIconImage(image.getImage());	
		}
}