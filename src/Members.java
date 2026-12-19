package Members;
import javax.swing.*;
import java.awt.*;

public class Members extends JFrame{
	
	public Members(){
		JFrame f = new JFrame();
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JButton members = new JButton();
		members.setBounds(280, 300, 400, 150);
		members.addActionListener(e -> new Members());
		members.setText("Os manos");
		f.buttonProperties(members);
		
	
	
	}



}

