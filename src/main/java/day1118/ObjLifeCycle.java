package day1118;

/**
 * 일반 클래스의 생명주기
 */
public class ObjLifeCycle {
	private String name;
	
	public ObjLifeCycle(String name) {
		this.name = name;
		System.out.println(name + "님이 입사하셨습니다.");
	}//ObjLifeCycle
	
	public void work() {
		System.out.println("일을 하고 있습니다.");
	}
	
	@Override
	protected void finalize() throws Throwable {
		System.out.println("일 안 하고 논 " + name + "님 퇴사");
	}

	
	public static void main(String[] args) {
		ObjLifeCycle olc = new ObjLifeCycle("나경원");
		olc = new ObjLifeCycle("윤자빈");
		olc = new ObjLifeCycle("남지우");
		
		System.gc(); //Garbage Collector 호출: JVM에서 더 이상 참조되지 않는 객체를 소거
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		olc.work();
		
	}

}
