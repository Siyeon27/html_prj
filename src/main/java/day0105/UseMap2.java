package day0105;

import java.util.HashMap;
import java.util.Map;

public class UseMap2 {

	public static void main(String[] args) {
		//병조, 지원, 승준을 찾아 사용하고 싶다. => Map
		
		//1. Map을 생성하여 객체를 할당
		//Person은 execute method를 가지고 있기 때문에, 자식의 method를 호출할 수 있다.
		Map<String, Person> map = new HashMap<String, Person>();
		
		map.put("min", new ByeongJo());
		map.put("lee", new JiWon());
		map.put("choi", new SeoungJun());
		
		//2. key를 사용하여 객체를 얻기 > 줄이고 싶다
		String key = "choi";
		
		if(map.containsKey(key)) {
			Person person = (Person)map.get(key);
			System.out.println(person.execute());
		}
		
	}//main
}//class