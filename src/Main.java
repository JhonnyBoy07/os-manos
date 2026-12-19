import javax.swing.*;
import java.awt.*;


public class Main {
	public static void main(String[] args){
		
		JFrame frame = new JFrame();
		frame.setTitle("O Recap dos Fodidos");
		frame.setSize(420, 420);
		
		
		ImageIcon image = new ImageIcon("image.jpg");
		frame.setIconImage(image.getImage());
		frame.getContentPane().setBackground(new Color(0X222021));
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
}
