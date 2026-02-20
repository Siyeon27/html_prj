package day0908.exam0908;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Exam0908InfoEvent implements ActionListener {
	private Exam0908InfoDesign exi;
	
	public Exam0908InfoEvent(Exam0908InfoDesign exi) {
		this.exi = exi;
	}
	
	@Override
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource() == exi.getJbtnClose()) {
			exi.dispose();
		}
	}
}
