import javax.swing.*;
import java.awt.*;

public class Members extends JFrame{
	
	public Members(){
		Frame f = new Frame();
		f.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
		
		JButton t = new JButton();
		t.setBounds(280, 300, 400, 150);
		t.addActionListener(e -> torto());
		t.setText("Torto");
		f.buttonProperties(t);
		

	}

	private void torto(){
		Frame f = new Frame();
		
	}


}

