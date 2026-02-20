package day0908;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class UseKeyboardInput {
	public UseKeyboardInput() {
		System.out.println("아무 키나 누르고 엔터를 치세요");
		
//		InputStream is = System.in;
//		InputStreamReader isr = new InputStreamReader(is);
//		BufferedReader br = new BufferedReader(isr);
//		String msg = br.readLine();
		
//		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		try {
//			int readData = System.in.read(); // 사용자가 키를 누르고 엔터를 칠 때까지 기다림
//			System.out.println("입력값: " + (char)readData);
			
			//모든 입력값을 읽어들일 수 있으나 한글은 읽어들일 수 없
//			int readData = 0;
//			while((readData = System.in.read()) != -1) {
//				System.out.println((char)readData);
//			}
			
			//입력 값을 적재(Buffer)하여 줄 단위로 읽어 들이기
			//한글이 깨지지 않도록 줄 단위로 읽어들이는 기능을 가진 스트림을 생성하고
			//키보드에서 입력된 값을 읽어들이기 위해 8bit 스트림과 연결을 한다
			
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			String msg = br.readLine();
			System.err.println("입력값: " + msg);
			
			//static인 stream은 Java 가상 머신(JVV)에서 하나의 스트림으로 존재하므로
			//연결을 끊으면 프로그램이 실행중인 상태에서는 절대로 연결되지 않는다
			//in, out, err은 연결을 끊지 않는다
//			br.close();
			
			System.out.println("아무 키나 누르셈");
			br = new BufferedReader(new InputStreamReader(System.in));
			msg = br.readLine();
			
			System.out.println("두 번째 입력: " + msg);
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}//UseKeyboardInput
	
	public static void main(String[] args) {
		new UseKeyboardInput();
	}//main
}//class
