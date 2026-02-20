package day0812;

/**
 * 제시된 요금표를 사용하여 콘솔에 출력하는 코드를 작성
 */
public class Work0811 {
	public static final int TOWN_BUS = 1200; // 마을버스
	public static final int BUS = 1500; // 버스
	public static final int SUBWAY = 1550; // 지하철
	public static final int FLAG_MONTH = 20; // 한 달 기준 일
	
	public static void main(String[] args) {
		int distance = 0;
		distance = Integer.parseInt(args[1]);
		
		if( args[0].equals("마을버스") || args[0].equals("버스") || args[0].equals("지하철")) {
			int defaultCharge = 0; //기본요금 저장하는 변수
			int extraCharge = 0; // 초과요금 저장하는 변수
			int excessDistance = 5; // 초과된 거리
			
			//교통수단별 기본요금 구하기
			if(args[0].equals("마을버스")) {
				defaultCharge = TOWN_BUS;
			} else if(args[0].equals("버스")) {
				defaultCharge = BUS;
			} else {
				defaultCharge = SUBWAY;
			}
			
			//기본 거리를 초과했을 때, 초과 요금을 구하기
			if(distance > 10) {
				extraCharge = ( distance - 10 + excessDistance - 1 ) / 5;
			}
			
			System.out.println("입력하신 교통 수단은 [" + args[0] + "] 이고, 이동 거리는 [" + distance  
					+ "km] 입니다.");
			System.out.println("교통 수단의 기본 요금 [" + defaultCharge + "] 원 입니다.");
			System.out.println("편도 요금 [" + (defaultCharge + extraCharge) + "] 원 입니다.");
			System.out.println("왕복 요금 [" + ((defaultCharge + extraCharge) * 2) + "] 원 입니다.");
			System.out.println("한 달 요금 [" + FLAG_MONTH + "일] 기준 총 교통요금 [" + 
			(((defaultCharge + extraCharge) * 2) * FLAG_MONTH) + "] 원 입니다.");
		}else {
			System.out.println("입력하신 교통수단은 대중쇼통이 아닙니다.");
		}
	}
}
