package day0820;

public class RunResidentNumber {
	public void runResidentNumber(String residentNumber) {
		//업무를 제공하는 클래스를 객체화
		ResidentNumber rn = new ResidentNumber(residentNumber);
		//생성자를 통해서 입력된 값이 rn 객체에 instance variable 할당
		System.out.println("입력 주민번호 " + rn.getResidentNumber());
		
		if(rn.checkResidentNumberLength()) {
			if(rn.checkResidentNumberDash()) {
				System.out.println("생년월일: " + rn.birthDay());
				System.out.println("나이: " + rn.age());
				System.out.println("성별: " + rn.gender());
				System.out.println("구분: " + rn.checkLocal());
				System.out.println("띠: " + rn.birthYearAnimal());
			} else {
				System.out.println(" - 가 정상 위치 아님");
			}
		} else {
			System.out.println("14자리 아님");
		}
	}
	
	public static void main(String[] args) {
		RunResidentNumber rrn = new RunResidentNumber();
		String residentNumber = "950820-1234567";
//		String residentNumber = "020820-3234567";
//		String residentNumber = "950820-123456";
//		String residentNumber = "95082-01234567";
		
		rrn.runResidentNumber(residentNumber);
	}
}
