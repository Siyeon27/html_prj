package day0822.exam0822;

public class Husky extends Dog{
	private String breed;
	
	public Husky() {
		breed = "허스키";
	}
	
	public Husky(String name) {
		setName(name);
		breed = "허스키";
	}
	
	@Override
	public String bark() {
		return getName() + "이(가) 근엄하게 컹컹 짖는다.";
	}
}
