package FourthDay;

import java.awt.GridLayout;
import java.awt.TextField;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class LoginPanelExample extends JPanel{
	
	LoginPanelExample(){
		setLayout(new GridLayout(3,2,1,1));
		add(new JLabel("User Name : "));
		add(new TextField(10));
		add(new JLabel("PassWord : "));
		add(new TextField(10));
		add(new JButton("Login"));
		
	}
		public static void main(String[] args) {
			
			JFrame frame = new JFrame();
			frame.setSize(450,500);
			frame.setTitle("Login Panel");
			frame.add(new LoginPanelExample());
			
			frame.setVisible(true);
			
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}