package FourthDay;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JFrame;

public class EventListnerExample{
	public static void main(String[] args) {
		
		JButton btn = new JButton();
		
		btn.addActionListener(e -> {
			System.out.println("Button Clicked");
		});
		
		btn.setPreferredSize(new Dimension(85,50));
		JFrame frame = new JFrame();
		frame.setSize(500,400);
		frame.setTitle("Event Listner");
		frame.setVisible(true);
		frame.setLayout(new BorderLayout());
		frame.add(btn,BorderLayout.SOUTH);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}