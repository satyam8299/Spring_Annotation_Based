package cs.stud;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component
public class Stud {
	@Value("101")
	private int id ;
	@Value("Satyam")
	private String name;
	@Value("98XXXXXXXX")
	private  String mobno;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMobno() {
		return mobno;
	}
	public void setMobno(String mobno) {
		this.mobno = mobno;
	}
	public void display() {
	System.out.println("ID : " + id);
    System.out.println("Name : " + name);
    System.out.println("Mobile No : " + mobno);
	}
}
