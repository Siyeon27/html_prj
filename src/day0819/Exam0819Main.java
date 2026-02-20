package day0819;

public class Exam0819Main {
	public static void main(String[] args) {
		Exam0819 ex = new Exam0819();
		
		String residentNum = "123456-8123456";
		
		if(ex.checkLetter(residentNum)) {
			if(ex.checkDash(residentNum)) {
				System.out.println(ex.returnBirth(residentNum));
				System.out.println(ex.calculateAge(residentNum));
				System.out.println(ex.checkGender(residentNum));
				System.out.println(ex.checkForeigner(residentNum));
				System.out.println(ex.checkZodiac(residentNum));
			} else {
				System.out.println(" '-' 가 올바른 곳에 있지 않습니다");
			}
		} else {
			System.out.println("14자 이하입니다 다시 해보세요");
		}
		
//		if(객체명 3번()) {
//			if(4번) {
//				5
//				6
//				7
//				8
//				9
//			} else {
//				'-' 틀림
//			}
//		} else {
//			14자 이하
//		}
	}
}
