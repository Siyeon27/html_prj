package day0826;

//import는 각각 클래스나 interface를 import 할 수 있다
//import java.util.ArrayList;
//import java.util.Date;
//import java.util.List;

import java.util.*;

public class TestImport {
	public static void main(String[] args) {
		Date d = new Date();
		//클래스의 이름이 같고 패키지가 다르면
		//하나는 import로 하나는 full path를 사용하게 됨( 둘 다 import는 안 됨 )
		java.sql.Date d2 = new java.sql.Date(1L);
		
		List l = new ArrayList();
	}//main
}//class
