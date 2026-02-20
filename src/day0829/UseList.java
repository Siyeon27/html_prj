package day0829;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

/**
 * java.util.List의 사용
 */
public class UseList {
	public void useArrayList() {
		//1. 생성 List<E> list = new ArrayList<E>();
		List<String> list = new ArrayList<String>();
		//2. 값 할당 list.add(값)
		list.add("Java");
		list.add("Oracle");
		list.add("JDBC");
		list.add("HTML");
		
		list.add(1, "CSS");
		
		System.out.println(list.size() + " / " + list);
		
		//리스트의 모든 방의 값 얻기
//		for(int i = 0; i < list.size(); i++) {
//			System.out.println(list.get(i));
//		}//end for
		
		//Iterator 사용
		System.out.println("--Iterator 사용");
		
		Iterator<String> ita = list.iterator();
		
		while(ita.hasNext()) {
			System.out.println(ita.next());
		}
		
		System.out.println("Iterator 사용 2 시작");
		while(ita.hasNext()) {
			System.out.println(ita.next());
		}
		//출력되지 않음: 중복해서 사용 불가
		System.out.println("Iterator 사용 2 끝");
		
		//개선for
		for(String ele : list) {
			System.out.println(ele);
		}
		
		//배열로 복사
		//1. Generic과 동일한 데이터형으로 배열 생성
		String[] strArr = new String[list.size()];
		//2. 복사
		list.toArray(strArr);
		
		//리스트의 방의 값 삭제
		//리스트의 인덱스로 삭제
		list.remove(1);
		//방의 값으로 삭제) 중복 값이 있다면 왼 -> 오로 진행하며 처음 일치하는 값만 삭제
		list.remove("금요일");
		
		//리스트의 모든 방을 삭제
		list.clear();
		
		System.out.println(list.size() + " / " + list);
		System.out.println(strArr + " / " + Arrays.toString(strArr));
		
//		List<int> list2 = new ArrayList<E>(); //Generic에는 기본형을 사용할 수 없다
		List<Integer> list2 = new ArrayList<Integer>();
		
		//int( 기본형 - 값_, Integer(참조형 - 주소)
		Integer i = Integer.valueOf(2025);
		System.out.println(i.hashCode()); //hashCode() Override
		int j = 8;
//		System.out.println(j.hashCode()); //기본형은 method를 호출할 수 없다
		System.out.println(j);
		
		list2.add(i);
		list2.add(j);
		list2.add(Integer.valueOf(j)); // autoboxing: 기본형 데이터형을 입력하면 컴파일러가 자동으로 
		//wrapper class 를 사용하여 객체로 생성하고 입력해주는 것
		
		Integer i2 = list2.get(0); // 객체가 입력되었으니 객체가 나와야 함
		int j2 = list2.get(0); // 객체가 나왔는데 기본형 할당
		
		//unboxing 객체가 리스트에 반환되어 wrapper class가 가지고 있는 기본형을 반환하는 method를 호출하여
		//기본형 데이터형에 할당하는 것
		int j3 = list2.get(0).intValue();
		int j4 = ((Integer)list2.get(0)).intValue();
		
		System.out.println(list2);
		System.out.println(i2 + " / " + j2 + " / " + j3);
	}//useArrayList
	
	public void useVector() {
		//1. 생성 List<E> list = new ArrayList<E>();
				List<String> list = new Vector<String>();
				//2. 값 할당 list.add(값)
				list.add("안녕하세요?");
				list.add("오늘은");
				list.add("금요일");
				list.add("내일도");
				list.add("금요일");
				
				System.out.println(list.size() + " / " + list);
				
				//리스트의 모든 방의 값 얻기
//				for(int i = 0; i < list.size(); i++) {
//					System.out.println(list.get(i));
//				}//end for
				
				//개선for
				for(String ele : list) {
					System.out.println(ele);
				}
				
				//배열로 복사
				//1. Generic과 동일한 데이터형으로 배열 생성
				String[] strArr = new String[list.size()];
				//2. 복사
				list.toArray(strArr);
				
				//리스트의 방의 값 삭제
				//리스트의 인덱스로 삭제
				list.remove(1);
				//방의 값으로 삭제) 중복 값이 있다면 왼 -> 오로 진행하며 처음 일치하는 값만 삭제
				list.remove("금요일");
				
				//리스트의 모든 방을 삭제
				list.clear();
				
				System.out.println(list.size() + " / " + list);
				System.out.println(strArr + " / " + Arrays.toString(strArr));
	}//useVector
	
	public void useLinkedList() {
		//1. 생성 List<E> list = new ArrayList<E>();
				List<String> list = new LinkedList<String>();
				//2. 값 할당 list.add(값)
				list.add("안녕하세요?");
				list.add("오늘은");
				list.add("금요일");
				list.add("내일도");
				list.add("금요일");
				
				System.out.println(list.size() + " / " + list);
				
				//리스트의 모든 방의 값 얻기
//				for(int i = 0; i < list.size(); i++) {
//					System.out.println(list.get(i));
//				}//end for
				
				//개선for
				for(String ele : list) {
					System.out.println(ele);
				}
				
				//배열로 복사
				//1. Generic과 동일한 데이터형으로 배열 생성
				String[] strArr = new String[list.size()];
				//2. 복사
				list.toArray(strArr);
				
				//리스트의 방의 값 삭제
				//리스트의 인덱스로 삭제
				list.remove(1);
				//방의 값으로 삭제) 중복 값이 있다면 왼 -> 오로 진행하며 처음 일치하는 값만 삭제
				list.remove("금요일");
				
				//리스트의 모든 방을 삭제
				list.clear();
				
				System.out.println(list.size() + " / " + list);
				System.out.println(strArr + " / " + Arrays.toString(strArr));
	}//useLinkedList
	
	public static void main(String[] args) {
		UseList ul = new UseList();
		
		System.out.println("--ArrayList");
		ul.useArrayList();
		
		System.out.println("--Vector");
		ul.useVector();
		
		System.out.println("--LinkedList");
		ul.useLinkedList();
	}//main
}//class
