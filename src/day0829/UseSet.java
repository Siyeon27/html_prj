package day0829;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/**
 * 검색 기능이 없고 중복값 저장하지 않고 값은 순서대로 입력되지 않는다
 */
public class UseSet {
	public UseSet() {
		//1. 생성
		Set<String> set = new HashSet<String>();
		//2. 값 할당 - 순서대로 입력되지 않는다
		set.add("Java");
		set.add("Oracle");
		set.add("JDBC");
		set.add("HTML");
		set.add("CSS");
		set.add("Java"); // 중복 값은 저장하지 않는다
		
		System.out.println(set.size() + " / " + set);
		
		//3. 값 얻기
//		System.out.println(set.get(0)); //검색의 기능이 없다 -> 따라서 Iterator을 사용
		Iterator<String> ita = set.iterator();
		String element = "";
		
		while(ita.hasNext()) {
			element = ita.next();
			System.out.println(element);
		}//end while
		
		System.out.println("--개선된 for");
		
		for(String ele : set) {
			System.out.println(ele);
		}
		
		//배열로 복사
		String[] strArr = new String[set.size()];
		set.toArray(strArr);
		
		//삭제
		set.remove("JDBC");
		set.clear();
		
		System.out.println(Arrays.toString(strArr));
	}//UseSet
	
	public static void main(String[] args) {
		new UseSet();
	}//main
}//class
