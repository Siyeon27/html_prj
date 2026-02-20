package day0806;
/**
Wrapper Class 사용: 기본형 데이터형곽 같은 이름이거나 유사한 이름을 가진 class들
기본형 데이터형은 변수의 선언, 값 할당, 사용의 일만 하는데 Wrapper class는 객체가 제공하는 다양한 기능을 사용할 수 있다
byte b = 0;
String s = b; =>할 수 없음
Byte bObj = new Byte( b );
or
Byte bObj = Byte.valueOf( b );

String s = bObj.toString(); => byte의 값을 String에 넘겨줄 수 있음(할당 가능)
*/
class UseWrapperClass {
	public static void main(String[] args) {
		float f = 8.6F; //기본형 데이터형: 기능 없음
		Float fObj = new Float( f ); //Java SE 8 까지 생성자르 사용하여 객체 생성
		Float fObj2 = Float.valueOf( f ); //Java SE 9 부터는 생성자가 아닌 valueOf method를 사용하여 객체 얻어 사용
		
		//wrapper class는 다양한 기능을 가짐
		//int i = f; error, wrapper class의 기능을 사용하여 다양한 일을 수행
		int i = fObj.intValue();
		String s = fObj2.toString();
		
		System.out.println("i: " + i + ", s: " + s );
	}//main
}//class
