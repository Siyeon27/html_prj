package day0807;
class Exam0807 {
	public static final int MONTH_PIN_MONEY = 300000;
	public static final int MONTH_NUMBER_DAYS = 20;
	
	public static void main(String[] args) {
		int oneWayTrip = 4000;
		int lunchFee = 7000;
		
		System.out.println("=====출력1=====");
		System.out.println("한 달 용돈 " + MONTH_PIN_MONEY + "원, 하루 용돈 " + MONTH_NUMBER_DAYS + "일 기준 " + (MONTH_PIN_MONEY / MONTH_NUMBER_DAYS) + "원 입니다.");
		System.out.println("하루 지출 내역은 편도 교통비 " + oneWayTrip + "원, 왕복 교통비 " + (oneWayTrip * 2) + " 원, 점심 식대 " + lunchFee + "원으로 ");
		System.out.println("총 " + (oneWayTrip + lunchFee) + "원 지출된다.");
		System.out.println("한달이 지났을때의 잔액은 " + (MONTH_PIN_MONEY - ((oneWayTrip + lunchFee) * MONTH_NUMBER_DAYS)) + "원 입니다." );
		
		System.out.println("=====출력2=====");
		
		System.out.println("byte 최소값 " + (Byte.MIN_VALUE) + " ~ 최대값 " + (Byte.MAX_VALUE));
		System.out.println("char 최소값 " + ((double)Character.MIN_VALUE) + " ~ 최대값 " + ((double)Character.MAX_VALUE));
		System.out.println("short 최소값 " + (Short.MIN_VALUE) + " ~ 최대값 " + (Short.MAX_VALUE));
		System.out.println("int 최소값 " + (Integer.MIN_VALUE) + " ~ 최대값 " + (Integer.MAX_VALUE));
		System.out.println("long 최소값 " + (Long.MIN_VALUE) + " ~ 최대값 " + (Long.MAX_VALUE));
		System.out.println("float 최소값 " + ((float)Float.MIN_VALUE) + " ~ 최대값 " + ((float)Float.MAX_VALUE));
		System.out.println("double 최소값 " + (Double.MIN_VALUE) + " ~ 최대값 " + (Double.MAX_VALUE));
	}
}
