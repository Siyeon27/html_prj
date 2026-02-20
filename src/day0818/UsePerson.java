package day0818;

/**
 * 사람을 사용하기 위해 사람을 대상으로 추상화를 해낸 클래스를 사용하는 클래스
 */
public class UsePerson {
	/**
	 * java application
	 * @param args
	 */
	public static void main(String[] args) {
		Person ogong = new Person(); // 눈 2개, 코 1개, 입 1개인 손오공 객체 생성
		Person jinban = new Person(3, 1, 1);
		
		ogong.setName("손오공");
		jinban.setName("천진반");
		
		// 오공 객체가 가진 눈, 코. 입의 개수와 이름을 콘솔에 출력
		System.out.println(ogong.getName() + "은 눈 " + ogong.getEye() + "개, 코 " + ogong.getNose() + "개, 입 " + ogong.getMouth() + "개를 가진다");
		// 천진반 객체가 가진 눈, 코. 입의 개수와 이름을 콘솔에 출력
		System.out.println(jinban.getName() + "은 눈 " + jinban.getEye() + "개, 코 " + jinban.getNose() + "개, 입 " + jinban.getMouth() + "개를 가진다");
		
		//객체 생성
		Person hGD = new Person(); // 인스턴스 변수 초기화
		Person clarck = new Person();
		//객체 사용( 객체가 제공하는 기능을 사용 )
		
		// 객체가 가지고 있어야할 기본 값을 설정
		hGD.setEye(2);
		hGD.setNose(1);
		hGD.setMouth(1);
		hGD.setName("홍길동");
		
		clarck.setEye(2);
		clarck.setNose(1);
		clarck.setMouth(1);
		clarck.setName("Clark");
		
		System.out.println(hGD.eat());
		System.out.println(clarck.eat());
		
		System.out.println(hGD.eat("국밥", 1));
		System.out.println(clarck.eat("스테이크", 10));
	}
}
