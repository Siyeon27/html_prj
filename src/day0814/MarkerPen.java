package day0814;

/**
 * 마카펜을 객체모델링(추상화)하여 구현한 클래스<br>
 * 명사적인 특징: 뚜껑, 몸체, 색깔<br>
 * 동사적인 특징: 쓰는 일<br>
 * 일반 클래스로 객체화를 하여 사용하게 된다<br>
 * MarkerPen 객체명 = new MarkerPen();
 */
public class MarkerPen {
	private int cap;
	private int body;
	private String color;
	
	//기본 생성자
	MarkerPen(){
		this(2, 1, "검은");
	}
	//매개변수 있는 생성자 정의 ( 뚜껑, 몸체, 색을 받는 일)
	MarkerPen(int cap, int body, String color){
		this.cap = cap;
		this.body = body;
		this.color = color;
	}
	/**
	 * 마카펜의 동사적인 특징인 쓰는 일을 수현한 method<br>
	 * 입력받은 메시지를 칠판에 쓰는 일입니다<br>
	 * @param msg 칠판에 쓸 메시지 <br>
	 * @return 쓰는 행동
	 */
	public String write(String msg) {
		return color + "색인 마카펜으로 칠판에 \"" + msg + "\"를 쓴다. ";
	}
	

	/**
	 * 생성된 마카펜 객체에 설정된 뚜껑 개수를 반환하는 일
	 * @return 뚜껑의 수
	 */
	public int getCap() { return cap; }
	/**
	 * 생성된 마카펜 객체에 뚜껑의 수를 설정하는 일
	 * @param cap 설정할 뚜껑의 수
	 */
	public void setCap(int cap) { this.cap = cap; }
	
	/** 
	 * 생성된 마카펜 객체에 설정된 몸체의 개수를 반환하는 일
	 * @return 몸체의 수
	 */
	public int getBody() { return body; }
	/**
	 * 생성된 마카펜 객체에 몸체의 수를 설정하는 일
	 * @param body 설정할 몸체의 수
	 */
	public void setBody(int body) { this.body = body; }
	
	/**
	 * 생성된 마카펜 객체의 색깔을 반환하는 일
	 * @return 마카펜의 색
	 */
	public String getColor() { return color; }
	/**
	 * 생성된 마카펜 객체에 색깔을 설정하는 일
	 * 색은 검은색, 파란색, 빨간색으로만 설정 가능하고, 다른 값이 입력되면 검은색으로 설정한다
	 * @param color 설정할 마카펜의 색 - 검은, 파란, 빨간
	 */
	public void setColor(String color) {
		if(color.equals("빨간") || color.equals("검은") || color.equals("파란")) {
			this.color = color;
		} else{
			 color = "검은";
		}
	}
}
