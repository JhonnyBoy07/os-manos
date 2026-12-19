import Members.Members;
import Trophies.Trophies;

import javax.swing.*;

public class Recap extends JFrame {

	public Recap(){
		Frame f = new Frame();
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JButton members = new JButton();
		members.setBounds(280, 300, 400, 150);
		members.addActionListener(e -> new Members());
		members.setText("Os manos");
		f.buttonProperties(members);
		
		
		JButton trophies = new JButton();
		trophies.setBounds(1240, 300, 400, 150);
		trophies.addActionListener(e -> new Trophies());
		trophies.setFocusable(false);
		trophies.setText("Trofeus dos manos");
		f.buttonProperties(trophies);
	}
	
	

}
