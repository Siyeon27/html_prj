package day0812;

public class Exam0808 {
	public static final int BUS_VILLAGE = 1200;
	public static final int BUS = 1500;
	public static final int SUBWAY = 1550;
	public static final int MONTH = 20;
	
	public static void main(String[] args) {
		String transportationType = args[0];
		int moveInstance = Integer.parseInt(args[1]);
		int oneWayFee = 0;
		
		switch ( transportationType ) {
		case "마을버스": {
			if(moveInstance > 10) {
				if((moveInstance - 10) % 5 == 0) {
					oneWayFee = ((moveInstance - 10) / 5) * 100  + BUS_VILLAGE;
				}else {
					oneWayFee = ((moveInstance - 10) / 5 + 1) * 100  + BUS_VILLAGE;
				}
			} else {
				oneWayFee = BUS_VILLAGE;
			}
			System.out.println("입력하신 교통수단은 " + transportationType + " 이고, "
					+ "이동 거리는 " + moveInstance + "km 입니다.");
			System.out.println("교통 수단의 기본 요금: " + BUS_VILLAGE);
			System.out.println("편도 요금: " + oneWayFee);
			System.out.println("왕복 요금: " + oneWayFee);
			System.out.println("한 달 20일 기준 총 교통 요금 " + oneWayFee * MONTH + "원 입니다. ");
			break;
		} case "버스" : {
			if(moveInstance > 10) {
				if((moveInstance - 10) % 5 == 0) {
					oneWayFee = ((moveInstance - 10) / 5) * 100  + BUS;
				} else {
					oneWayFee = ((moveInstance - 10) / 5 + 1) * 100  + BUS;
				}
			} else {
				oneWayFee = BUS;
			}
			
			System.out.println("입력하신 교통수단은 " + transportationType + " 이고, "
					+ "이동 거리는 " + moveInstance + "km 입니다.");
			System.out.println("교통 수단의 기본 요금: " + BUS);
			System.out.println("편도 요금: " + oneWayFee);
			System.out.println("왕복 요금: " + oneWayFee);
			System.out.println("한 달 20일 기준 총 교통 요금 " + oneWayFee * MONTH + "원 입니다. ");
			break;
		} case "지하철" : {
			if(moveInstance > 10) {
				if((moveInstance - 10) % 5 == 0) {
					oneWayFee = ((moveInstance - 10) / 5) * 100  + SUBWAY;
				}else {
					oneWayFee = ((moveInstance - 10) / 5 + 1) * 100  + SUBWAY;
				}
			} else {
				oneWayFee = SUBWAY;
			}
			
			System.out.println("입력하신 교통수단은 " + transportationType + " 이고, "
					+ "이동 거리는 " + moveInstance + "km 입니다.");
			System.out.println("교통 수단의 기본 요금: " + SUBWAY);
			System.out.println("편도 요금: " + oneWayFee);
			System.out.println("왕복 요금: " + oneWayFee);
			System.out.println("한 달 20일 기준 총 교통 요금 " + oneWayFee * MONTH + "원 입니다. ");
			break;
		}
		default:
			System.out.println("대중교통 수단이 아닙니다");
		}
	}
}
