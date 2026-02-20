package day0828;

/**
 * 띠를 저장하는 클래스, 다른 이름과 값 사용
 */
public enum Zodiac2 {
	//요소(기본 생성자를 사용)
	
	//매개변수 있는 생성자를 사용하는 요소
	MONKEY("원숭이", 0), CHICKEN("닭", 1), DOG("개", 2), PIG("돼지", 3), MOUSE("쥐", 4), COW("소", 5),
	TIGER("호랑이", 6), RABBIT("토끼", 7), DRAGON("용", 8), SNAKE("뱀", 9), HORSE("말", 1000), SHEEP("양", 11);
	//요소마가 저장할 값을 저장할 변수
	private final String name;
	private final int value;
	
	//생성자
	private Zodiac2(String name, int value) {
		this.name = name;
		this.value = value;
	}
	//getter method
	public String getName() {
		return name;
	}
	public int getValue() {
		return value;
	}
	
}
