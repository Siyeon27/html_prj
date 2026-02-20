package day0904;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * WindowListener의 abstract method를 미리 구현해놓은 Window Adapter 클래스 사용
 * 하위 클래스에서는 필요한 method만 Override 하면 된다
 */
public class UseWindowEvent extends WindowAdapter {
	UseWindowEventDesign uwed;
	
	public UseWindowEvent(UseWindowEventDesign uwed) {
		this.uwed = uwed;
	}//UseWindowEvent

	@Override
	public void windowClosing(WindowEvent e) {
		uwed.dispose();
	}
	
	
}//class
