package day0822;

public class UseChild {

	public static void main(String[] args) {
		Child c = new Child(); // 봉인 해제된 클래스
		Child2 c2 = new Child2(); // 봉인 해제된 클래스
		
		Parent c3 = new Child();
	}

}
