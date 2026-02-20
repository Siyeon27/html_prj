package day0822.exam0822;

public class Chihuahua extends Dog{
	private String breed;
	
	public Chihuahua() {
		breed = "치와와";
	}
	
	public Chihuahua(String name) {
		setName(name);
		breed = "치와와";
	}
	@Override
	public String bark() {
		return getName() + "이(가) 몸을 부들부들 떨어가며 컹컹 짖는다.";
	}
}
