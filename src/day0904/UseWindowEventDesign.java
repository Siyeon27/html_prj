package day0904;

import java.awt.Frame;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

import javax.swing.JFrame;

//인터페이스를 구현하면 추상메소드를 모두 Override 해야한다
public class UseWindowEventDesign extends Frame /*implements WindowListener*/ {
	public UseWindowEventDesign() {
		super("윈도우 이벤트 처리");
		
		//윈도우 이벤트 등록
		UseWindowEvent uwe = new UseWindowEvent(this);
		addWindowListener(uwe);
		
		setBounds(100, 100, 500, 400);
		setVisible(true);
	}//UseWindowEvent
	
	public static void main(String[] args) {
		new UseWindowEventDesign();
	}//main
/*
	@Override
	public void windowOpened(WindowEvent e) {
		System.out.println("Window Opened");
	}

	@Override
	public void windowClosing(WindowEvent e) {
		System.out.println("Window Closing...");
		dispose(); //윈도우 종료
	}

	@Override
	public void windowClosed(WindowEvent e) {
		System.out.println("Window Closed");
	}

	@Override
	public void windowIconified(WindowEvent e) {
		System.out.println("Window Iconfied");
	}

	@Override
	public void windowDeiconified(WindowEvent e) {
		System.out.println("Window Deiconified");
	}

	@Override
	public void windowActivated(WindowEvent e) {
		System.out.println("Window Activated");
	}

	@Override
	public void windowDeactivated(WindowEvent e) {
		System.out.println("Window Deactivated");
	}
	*/
}//class
