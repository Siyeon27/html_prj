package day0806;
/**
지역변수의 사용법을 알기 위한 클래스
*/

class  UseLocalVariable{
	/**
	Java Application으로 클래스를 만들기 위해서 main method를 선언
	*/
	public static void main(String[] args){
		//지역변수 사용
		
		//1. 선언: 데이터형 변수명, 자동 초기화가 되지 않음
		int myAge;
		//현재 일자를 저장하는 변수 선언
		int year;
		int month;
		int date;
		//답
		int dayOfMonth=6;
		//2. 값 할당
		myAge = 25;
		//현재 일자를 저장하는 변수에 값 할당
		year = 2025;
		month = 8;
		date = 6;
		//
		dayOfMonth=7;
		//3. 값 사용: 출력, 연산, 재할당
		System.out.println("내 나이는 " + myAge + "살"); //초기화(값 할당)되지 않은 변수를 사용하면 error
		//현재 일자를 저장하는 변수를 사용(출력)
		System.out.println("Today is: " + year + "/" + month + "/" + date);
		
		System.out.println(dayOfMonth);
		dayOfMonth=8;
		System.out.println(dayOfMonth);
		
//		int i = 2025;
		
		UseLocalVariable ulv = new UseLocalVariable();
		System.out.println(ulv);
	}//main
}//class
