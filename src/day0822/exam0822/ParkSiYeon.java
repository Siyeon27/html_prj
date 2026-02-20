package day0822.exam0822;

import day0822.Person;

/**
 * 1. 자신을 돌아보기 ^^ 차별점을 뽑고 Person 클래스를 상속받는 자신 클래스 만들고 차별점을 method로 작성 후 사용
 * 2. 다음을 대상으로 클래스를 만들고 사용해보세요
 * 		치와와, 허스키, 시츄를 대상으로 클래스 만들기(명사적 특징과 동사적 특징 구분하기)
 */
public class ParkSiYeon extends Person {
	private int energy;
	private String[] songName;
	
	public ParkSiYeon() {
		energy = 1;
		songName = new String[]{"추격자", "Fly", "This love"};
	}
	
	@Override
	public String eat() {
		return getName() + "은(는) 집에서 햄버거를 맛있게 먹었다";
	}
	
	public String energy(String songName) {
		String result = "";
		
		if(songName.isEmpty()) {
			energy = 1;
		}
		
		for(String inputName : this.songName) {
			if(inputName.equals(result)) {
				energy = 9;
				break;
			} else {
				energy = 3;
			}
		}
		
		result = songName + "의 노래를 부르니 " + energy + "의 에너지가 되었다!";
		
		return result;
	}
	
	public static void main(String[] args) {
		ParkSiYeon psy = new ParkSiYeon();
		
		psy.setName("박시연");
		System.out.println(psy.eat());
		System.out.println(psy.energy("추격자"));
	}
}
