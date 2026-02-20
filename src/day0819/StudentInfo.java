package day0819;

/**
 * 학생의 정보(하나의 데이터형으로 저장할 수 없는 복합적인 정보)를 저장하는 데이터형
 * 학생의 정보는 번호, 이름, 나이, 키, 몸무게로 이루어져 있다
 * StudentInfo 객체명 = new StudentInfo();
 */
public class StudentInfo {
	private int num;
	private String name;
	private int age;
	private double height;
	private double weight;
	
	/**
	 * 입력된 값으로 학생의 정보를 객체에 저장하는 생성자
	 * @param num 학생의 번호
	 * @param name 이름
	 * @param age 나이
	 * @param height 키
	 * @param weight 몸무게
	 */
	public StudentInfo(int num, String name, int age, double height, double weight) {
		this.num = num;
		this.name = name;
		this.age = age;
		this.height = height;
		this.weight = weight;
	}
	
	/**
	 * 학생의 번호를 변경하는 method
	 * @param num 변경할 번호
	 */
	public void setNum(int num) {
		this.num = num;
	}
	/**
	 * 학생의 번호를 얻는 일
	 * @return 학생의 번호
	 */
	public int getNum() {
		return num;
	}
	
	/**
	 * 학생의 이름을 변경하는 일
	 * @param name 변경할 이름
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * 학생의 이름을 반환하는 일
	 * @return 이름
	 */
	public String getName() {
		return name;
	}
	
	/**
	 * 학생 나이를 변경하는 일
	 * @param age 변경할 나이
	 */
	public void setAge(int age) {
		this.age = age;
	}
	/**
	 * 학생의 나이를 반환하는 일
	 * @return 나이
	 */
	public int getAge() {
		return age;
	}
	
	/**
	 * 학생 키를 변경하는 일
	 * @param height 변경할 키
	 */
	public void setHeight(double height) {
		this.height = height;
	}
	/**
	 * 학생의 키를 반환하는 일
	 * @return 키
	 */
	public double getHeight() {
		return height;
	}
	
	/**
	 * 학생 몸무게를 변경하는 일
	 * @param weight 변경할 몸무게
	 */
	public void setWeight(double weight) {
		this.weight = weight;
	}
	/**
	 * 학생의 몸무게를 반환하는 일
	 * @return 몸무게
	 */
	public double getWeight() {
		return weight;
	}
}
