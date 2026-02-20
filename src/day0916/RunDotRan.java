package day0916;

import java.util.Random;

public class RunDotRan extends Thread {
	@Override
	public void run() {
		double dRan = Math.random();
		int ranNum = (int)(dRan*10);
		System.out.print("loading");
		for(int i = 0; i < 15; i++) {
			System.out.print(".");
			try {
				Thread.sleep(500*new Random().nextInt(3));
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		System.out.println("finish");
	}
	
	public static void main(String[] args) {
		RunDotRan rdr = new RunDotRan();
		
		rdr.start();
	}
}
