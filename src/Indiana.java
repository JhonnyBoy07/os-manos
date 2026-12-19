package Members;
import javax.swing.*;

public class Indiana implements MemberStatus{
	private String name;
	private String tittle;
	private ImageIcon image;
	
	public Indiana(){
		this.name = "Madalena";
		this.tittle = "Indianä";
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
