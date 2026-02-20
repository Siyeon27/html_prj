package day0829.Exam0829;

public class Exam0829DTO {
	private int num;
	private String name;
	private int age;
	
	public Exam0829DTO() {}
	public Exam0829DTO(int num, String name, int age) {
		this.num = num;
		this.name = name;
		this.age = age;
	}
	
	public void setNum(int num) {
		this.num = num;
	}
	public int getNum() {
		return num;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	
	public void setAge(int age) {
		this.age = age;
	}
	public int getAge() {
		return age;
	}
}
