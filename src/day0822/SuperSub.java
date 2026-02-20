package day0822;

public class SuperSub extends SuperParent{
	int i;
	int k;
	
	@Override
	public String toString() {
		//부모 클래스와 자식 클래스가 같은 이름 method를 가지면 super로 구분하여 호출한다
		return super.toString() + " 안녕하세요? " + hashCode() + " / " + 
				Integer.toHexString(hashCode()) + " / " + getClass();
	}//toString
	int cnt = 0;
	
	public void printVariable() {
		System.out.println("오늘은 금요일"/* + ++cnt*/);
		//그냥 printVariable로 하면 재귀호출이 되므로 error
		super.printVariable(); // 부모의 printVariable method 호출
	}
	
	public void test() {
		System.out.println(this); //Object가 매개변수인 객체를 부르고 toString을 사용하여 객체가 가진 메시지를
		//호출하게 되어있음. 따라서 toString을 Override 하면 "안녕하세요"가 나옴
		
		i = 100; //부모와 자식에 같은 이름의 변수가 있다면 자신의 변수를 먼저 사용
		System.out.printf("test method i: %d, k: %d, 부모변수 j: %d, i: %d",
				i, k, j, super.i);
	}
	
	public static void main(String[] args) {
		SuperSub ss = new SuperSub();
		ss.test();
		System.out.println();
		ss.printVariable();
		System.out.println(ss);
	}

}
