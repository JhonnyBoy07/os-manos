package Members;
import javax.swing.*;

public class Burra implements MemberStatus {
	private String name;
	private String tittle;
	private ImageIcon image;
	
	public Burra(){
		this.name = "Joana";
		this.tittle = "Burra do Caralhö";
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
