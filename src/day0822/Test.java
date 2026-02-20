package day0822;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

//public final class Test extends Clark { //Clark는 자식 클래스를 가질 수 없다
public final class Test { //HongGilDong은 자식을 가질 수 있다
	@Override
	public String toString() {
		return "나는 주소가 싫어요";
	}
	
	/**
	 * work를 사용하시는 것 보다 work2(존재하지 않으나 추후에 만듦)를 사용하는게 좋을 것 같습니다
	 */
	@Deprecated
	public void work() {
		System.out.println("처음에는 잘 작동되었으나 추후에 제대로 동작을 안 할 수도 있다");
	}
	
	@SuppressWarnings({"unused","rawtypes", "deprecation"})
	public static void main(String[] args) throws FileNotFoundException {
		Thread t2 = new Thread();
		int i2;
		int i3;
		List l = new ArrayList();
		
		Test t = new Test();
		String s = new String("good to see you");
		@SuppressWarnings("removal")
		Integer i = new Integer(22);
		FileInputStream fis = new FileInputStream("c:/dev/env.bat");
		
		
		
		//t, s, i = 객체 (heap에 주소를 가짐) => 객체를 출력하면? heap의 주소가 출력
		System.out.println(t.toString());//Object
		System.out.println(s);//? toString() Overrider
		System.out.println(i);//Object toString() Overrider
		System.out.println(fis); //toString() Override X
		
		//매개변수로 Object이 선언된 println method를 호출하면 println method 안에서 
		//toString()를 호출하여 객체의 주소를 day0822.Test@5ca881b5 형태의 "문자열"로 
		//콘솔에 출력을 해준다
		
		Object obj = new Test();
		System.out.println(obj.toString());
		
		Date date = new Date();
		System.out.println(date.getYear());
		
		t.work();
		
	}
}
