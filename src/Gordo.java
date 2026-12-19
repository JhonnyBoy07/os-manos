package Members;

import javax.swing.*;
import java.awt.*;

public class Gordo implements MemberStatus{
	private String name;
	private String tittle;
	private ImageIcon image;
	
	public Gordo(){
		this.name = "André";
		this.tittle = "Gordö";
		this.image = null;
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
