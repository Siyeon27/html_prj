package day0916;

/**
 * running(CPU 사용) <-> block(CPU 비사용) method 사용
 */
public class UseSleep implements Runnable {
	@Override
	public void run() {
		//동시에 처리되어야 하는 코드 작성
		for(int i = 0; i < 10; i++) {
			System.out.println("i = " + (i*2));
			try {
				Thread.sleep(1000); //1초
			} catch (InterruptedException e) {
				//안 쉬러갔을 때의 처리
				e.printStackTrace();
			} 
		}//end for
	}//run
	
	public static void main(String[] args) {
		//runnable을 구현할 클래스를 객체화
		UseSleep us = new UseSleep();
		//Thread와 has a 관계를 설정
		Thread t = new Thread(us);
		//Thread의 start() 호출
		t.start();
	}//main
}//class
