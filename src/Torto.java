package Members;

import javax.swing.*;

public class Torto implements MemberStatus{
	private String name;
	private String tittle;
	private ImageIcon image;
	
	public Torto(){
		this.name = "João";
		this.tittle = "Tortö";
		this.image = new ImageIcon("torto.jpg");
	}
	
	@Override
	public String name() {
		return name;
	}
	
	@Override
	public String tittle() {
		return tittle;
	}
	
	@Override
	public ImageIcon prettyPicture() {
		return image;
	}
}
