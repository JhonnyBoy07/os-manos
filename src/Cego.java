package Members;
import javax.swing.*;

public class Cego implements MemberStatus{
	private String name;
	private String tittle;
	private ImageIcon image;
	
	public Cego(){
		this.name = "Heitor";
		this.tittle = "Cegö";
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
