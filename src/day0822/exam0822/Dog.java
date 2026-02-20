package day0822.exam0822;

public class Dog {
	private int eye, nose, mouth, leg, cute;
	private String name, fur;
	
	public Dog() {
		this(2, 1, 1, 4, 10, "북실북실");
	}
	
	public Dog(int eye, int nose, int mouth, int leg, int cute, String fur) {
		this.eye = eye;
		this.nose = nose;
		this.mouth = mouth;
		this.leg = leg;
		this.cute = cute;
		this.fur = fur;
	}
	
	public void setEye(int eye) {
		this.eye = eye;
	}
	public int getEye() {
		return eye;
	}
	
	public void setNose(int nose) {
		this.nose = nose;
	}
	public int getNose() {
		return nose;
	}
	
	public void setMouth(int mouth) {
		this.mouth = mouth;
	}
	public int getMouth() {
		return mouth;
	}
	
	public void setLeg(int leg) {
		this.leg = leg;
	}
	public int getLeg() {
		return leg;
	}
	
	public void setCute(int cute) {
		this.cute = cute;
	}
	public int getCute() {
		return cute;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	
	public void setFur(String fur) {
		this.fur = fur;
	}
	public String getFur() {
		return fur;
	}
	
	public String bark() {
		return name + "이(가) 컹컹 짖는다.";
	}
	public String bark(int decibel) {
		return name + "이(가) " + decibel + "로 컹컹 짖는다!";
	}
}
