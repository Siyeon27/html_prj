package day0828;

public class UseZodiacEnum {
	public static void main(String[] args) {
		//이넘요소 하나 출력
		System.out.println(Zodiac.CHICKEN);
		System.out.println("---------------------------------");
		System.out.println(Zodiac.HORSE + " 요소의 번호: " + Zodiac.HORSE.ordinal());
		System.out.println("---------------------------------");
		
		//이넘의 모든 값을 배열로 받아서 출력
		for(Zodiac z : Zodiac.values()) {
			System.out.println(z + " / "  + z.ordinal());
		}//end for
	}//main
}//class
