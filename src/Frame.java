import javax.swing.*;
import java.awt.*;

public class Frame extends JFrame {
	public Frame(){
		
		this.setSize(1920, 1080);
		this.setLayout(null);
		this.setVisible(true);
		this.getContentPane().setBackground(new Color(0X222021));
	}
	
	public void buttonProperties(JButton b){
		b.setFocusable(false);
		b.setFont(new Font("Arial",Font.BOLD,30));
		b.setForeground(new Color(0X0dbbda));
		b.setBackground(new Color(0X990099));
		
		this.add(b);
	}
	
}
