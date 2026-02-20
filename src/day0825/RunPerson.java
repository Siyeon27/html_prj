package day0825;

/**
 * 홍길동 클래스와 클락 클래스를 사용하는 일
 */
public class RunPerson {
	public void usePerson() {
		//객체 생성
		HongGilDong hgd = new HongGilDong();
		//부모 method 호출
		hgd.setName("홍길동");
		System.out.printf("%s은 눈 %d, 코 %d, 입 %d를 가진 객체입니다.\n",
				hgd.getName(), hgd.getEye(), hgd.getNose(), hgd.getMouth());
		System.out.println(hgd.eat());
		System.out.println(hgd.eat("국밥", 10));//국밥 한 그릇 10문
		
		//자신의 method 호출
		System.out.printf("%s의 싸움의 결과: \"%s\"이고, 싸움 레벨: %d 입니다. \n",
				hgd.getName(), hgd.fight(5), hgd.getLevel());
		System.out.printf("%s의 싸움의 결과: \"%s\"이고, 싸움 레벨: %d 입니다. \n",
				hgd.getName(), hgd.fight(7), hgd.getLevel());
		System.out.printf("%s의 싸움의 결과: \"%s\"이고, 싸움 레벨: %d 입니다. \n",
				hgd.getName(), hgd.fight(10), hgd.getLevel());
		
//		------------------------------------------------------------------------------------------
		
		Clark superman = new Clark();
		//부모 클래스의 method 사용
		superman.setName("클락 켄트");
		System.out.printf("%s은 눈 %d, 코 %d, 입 %d를 가진 객체입니다.\n",
				superman.getName(), superman.getEye(), superman.getNose(), superman.getMouth());
		System.out.println(superman.eat()); // 집에서 빵먹는 일
		System.out.println(superman.eat("스테이크", 10)); //스테이크를 레스토랑에서 10$
		
		//자신의 method
		System.out.printf("%s에게 돌을 던진 결과: \"%s\"이고, 힘 레벨 %d 입니다. \n",
				superman.getName(), superman.power("짱돌"), superman.power);
		System.out.printf("%s에게 다이아몬드 던진 결과: \"%s\"이고, 힘 레벨 %d 입니다. \n",
				superman.getName(), superman.power("다이아몬드"), superman.power);
		System.out.printf("%s에게 크립토나이트을 던진 결과: \"%s\"이고, 힘 레벨 %d 입니다. \n",
				superman.getName(), superman.power("크립토나이트"), superman.power);
		
		System.out.println("----------------------------------------------------------");
		String[] hongLang = hgd.language();
		String[] clarkLang = superman.language();
		
		for(int i = 0; i < hongLang.length; i++) {
			System.out.println(hongLang[i]);
		}

		for(String language : clarkLang) {
			System.out.println(language);
		}
		
		System.out.println("===interface를 구현한 method 호출===");
		
		System.out.println(superman.getName() + "은 양력을 " + superman.lift() + "로 얻고, "
				+ "날기 위한 추진력을 " + superman.thrust() + "로 얻는다");
	}//usePerson
	
	public static void main(String[] args) {
		new RunPerson().usePerson();
	}//main
}//class
