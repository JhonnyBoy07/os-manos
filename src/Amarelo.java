package Members;
import javax.swing.*;

public class Amarelo implements MemberStatus {
	private String name;
	private String tittle;
	private ImageIcon image;
	
	public Amarelo(){
		this.name = "Aron";
		this.tittle = "Amarelö";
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
