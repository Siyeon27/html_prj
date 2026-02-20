package day0822.exam0822;

public class UseDogs {
	public static void main(String[] args) {
		Dog tata = new Chihuahua("타타");
		Dog justin = new Husky("저스틴");
		Dog thth = new shihTzu("쓰쓰");
		
		System.out.println(tata.bark());
		System.out.println(tata.bark(120));
		
		System.out.println(justin.bark());
		System.out.println(justin.bark(90));
		
		System.out.println(thth.bark());
		System.out.println(thth.bark(80));
	}
}
