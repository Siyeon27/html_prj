package day0828;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class UseList {
	public UseList() {
		//1. 생성 Generic을 사용하지 않고 객체화
		List list = new ArrayList();
		//2. 값 할당 모든 값이 추가될 수 있음
		list.add(2025);
		list.add('A');
		list.add("안녕하세요?");
		list.add(2025.08);
		list.add(true);
		list.add(new Date());
		
		System.out.println(list.size());
		
		//3. 값 사용 - 값을 꺼내서 사용하는 error가 발생할 수 있다
		int i = (int)list.get(0);
		System.out.println(i);
	}
	
	public static void main(String[] args) {
		new UseList();
	}//main
}//class
