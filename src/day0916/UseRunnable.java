package day0916;

/**
 * Runnable을 구현
 */
//1. Runnable interface를 구현
public class UseRunnable implements Runnable {
	//2. run method override
	@Override
	public void run() {
		for(int i = 0; i < 500; i++) {
			System.out.println("run method=======> " + i);
		}
	}//run
	
	public void work() {
		for(int i = 0; i < 500; i++) {
			System.out.println("work method=======> " + i);
		}
	}//work
	
	public static void main(String[] args) {
		//4. Runnable을 구현한 클래스를 객체화
		UseRunnable ur = new UseRunnable();
		//5. Thread 클래스를 has a 관계로 생성
		Thread thread = new Thread(ur);
		//6. Thread 클래스의 객체에서 제공하는 start() 호출
		thread.start(); //start가 호출되면 has a 관계의 객체가 구현한 run 호출
		ur.work();
	}//main
}//class
