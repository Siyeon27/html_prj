package day0105;

import java.util.HashMap;
import java.util.Map;

public class UseMap {

	public static void main(String[] args) {
		//병조, 지원, 승준을 찾아 사용하고 싶다. => Map
		
		//1. Map을 생성하여 객체를 할당
		Map<String, Object> map = new HashMap<String, Object>();
		
		map.put("min", new ByeongJo());
		map.put("lee", new JiWon());
		map.put("choi", new SeoungJun());
		
		//2. key를 사용하여 객체를 얻기
		String key = "choi";
		
		if("min".equals(key)) {
			ByeongJo bj = (ByeongJo)map.get(key);
			System.out.println(bj.execute());
		}
		
		if("lee".equals(key)) {
			JiWon jw = (JiWon)map.get(key);
			System.out.println(jw.execute());
		}
		
		if("choi".equals(key)) {
			SeoungJun sj = (SeoungJun)map.get(key);
			System.out.println(sj.execute());
		}
		
		
	}//main
}//class