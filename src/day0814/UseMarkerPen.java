package day0814;

/**
 * 마카펜 클래스를 객체화하여 사용하는 클래스
 */
public class UseMarkerPen {
	
	/**
	 * 마카펜을 사용하는 method
	 */
	private void useMarker() {
		MarkerPen black = new MarkerPen();
		
		black.setColor("검은"); //값 설정과 유효성 검증을 묶어서 할 수 있다
		black.setBody(1);
		black.setCap(1);
		
		System.out.printf("마카펜 정보: 색 %s, 뚜껑 %d개, 몸체 %d개\n", black.getColor(), black.getCap(), black.getBody());
		
		System.out.println(black.write("장동우 바보"));
		
		MarkerPen blue = new MarkerPen();
		blue.setColor("파란");
		blue.setBody(1);
		blue.setCap(1);
		
		System.out.println(blue.write("남우현 바보"));
		
	}
	public static void main(String[] args) {
		UseMarkerPen ump = new UseMarkerPen();
		ump.useMarker();
	}
}
