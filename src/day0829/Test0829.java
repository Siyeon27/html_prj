package day0829;

import javax.swing.JOptionPane;

public class Test0829 {
	public Test0829() {
		String input = "";
		boolean exitFlag = false;
//		String flag = "1";
		
//		while(flag.equals("1")) {
//			flag = JOptionPane.showInputDialog("아래의 메뉴를 입력해주세요.\n 1. 입력, 2. 종료");
//		}
		
		do {
			input = JOptionPane.showInputDialog("아래의 메뉴를 입력해주세요.\n 1. 입력, 2. 종료");
			
			// 1을 입력하면 showInputDialog 계속 보여줌
			switch (input) {
			case "1": oneProcess(); break;
			case "2": exitFlag = true; break;
			default: JOptionPane.showMessageDialog(null, "입력은 1이나 2로 해주세요");
			}
		} while ( !exitFlag );
		
	}//Test0829
	
	public void oneProcess() {
		System.out.println("1번이 입력되었을 때의 처리");
	}
	
	public static void main(String[] args) {
		new Test0829();
	}//main
}//class
