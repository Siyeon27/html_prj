package day0818;

/**
 * this keyword 형식<br>
 * 지역 변수의 이름과 지역변수의 이름이 같을 때 각각의 변수를 식별하여 사용하기 위해<br>
 * this 키워드는 instatnce 영역에서만 사용됨( static 영역은 객체를 사용하지 않고 호출되기 때문에
 * 생성 객체의 주소 정보를 얻을 수 없다 )
 */
public class ThisKeyword {
	int i;
	
	//this를 사용하지 않으면 객체의 주소를 전달할 수 있는 데이터형으로 매개변수를 선언하고 호출하는 곳에서 객체를 argument로 입력하면 됨
//	public void setI(int i, ThisKeyword tk) {
//		tk.i = i;
//	}
	public void setI(int i) {
		this.i = i;
	}
	public int getI() {
		return i;
	}
	
	public void printThis() {
		System.out.println("this " + this);
	}
	
	public static void main(String[] args) {
		ThisKeyword tk = new ThisKeyword();
		ThisKeyword tk2 = new ThisKeyword();
		
		tk.printThis();
		tk2.printThis();
		
		tk.setI(2025); //method안에서 this가 호출하는 객체의 주소로 변환된다
		System.out.println(tk.getI());
	}
}
