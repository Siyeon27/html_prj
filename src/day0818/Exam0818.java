package day0818;

/**
 * 아래 대상(너구리, 신라면, 안성탕면)을 사용하여 객체 모델링 후, ClassDiagram을 그리고 클래스를 작성한 후 객체를 생성하여
 * 객체가 제공하는 기능을 사용해보기
 */
public class Exam0818 {
	private String type;
	private String company;
	private String taste;
	
	public Exam0818() {
		this("신라면", "농심", "매운 ");
	}
	
	public Exam0818(String type, String company, String taste) {
		if(type.equals("너구리") || type.equals("신라면") || type.equals("안성탕면")) {
			if(company.equals("농심")) {
				this.type = type;
				this.company = company;
				this.taste = taste;
			} else {
				System.out.println("잘못된 입력입니다");
			}
		} else {
			System.out.println("잘못된 입력입니다");
		}
	}
	
	public void cook() {
		if(this.taste != null) {
			System.out.println(this.type + " 라면을 조리하는 중");
		}
	}
	
	public void eat() {
		if(this.taste != null) {
			System.out.println(this.type + " 라면을 먹었다. " + this.taste + " 맛이 났다.");
		}
	}
}
