package day0806;
class Exam0806 {
	public static final int MONTHLY_WORK_DAY = 20;
	public static void main(String[] args) {
		char nameFirst = 'H';
		char nameSecond = 'G';
		char nameLast = 'D'; //한 글자만 출력할 땐 char
		
		int birthYear = 2000;
		
		System.out.println("=======첫 번째 출력=======");
		System.out.println("내 이름은 홍길동이고 이니셜은 " + nameFirst + nameSecond + nameLast + " 입니다.");
		System.out.println("태어난 해는 " + birthYear + "년 이고, ");
		System.out.println("나이는 " + (2025 - birthYear + 1) + "살 입니다.");
		
		double visionLeft = 10.2;
		double visionRight = 4.3;//double 권장. 실수에 float은 잘 안 씀
		
		System.out.println("=======두 번째 출력=======");
		System.out.println("왼눈 시력 " + visionLeft + " 오른눈 시력 " + visionRight + " 이고, 양안 시력은 " + ((visionLeft + visionRight)/2) + " 입니다.");
		
		int oneWayFare = 2000;
		int roundTripFare = oneWayFare * 2;
		
		System.out.println("=======세 번째 출력=======");
		System.out.println("편도 차비는 " + oneWayFare + "원, 왕복 차비는 " + roundTripFare + "원, 한 달 " + MONTHLY_WORK_DAY + "일 출근하면 월 교통비는 " + (roundTripFare * MONTHLY_WORK_DAY) +  "원 입니다. ");
		
		char uppercase = 'B';
		System.out.println("=======네 번째 출력=======");
		System.out.println("대문자 '" + uppercase + "'의  unicode 값은 " + (int)uppercase + "입니다. '" + uppercase + "'에 32를 더하면 소문자 '" + (char)((int)uppercase + 32) + "'를 만들 수 있습니다.");
	}
}
