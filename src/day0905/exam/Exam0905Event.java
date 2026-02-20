package day0905.exam;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultListModel;
import javax.swing.JFrame;
import javax.swing.JTextField;

public class Exam0905Event extends JFrame implements ActionListener {
	private Exam0905 ex;
	
	public Exam0905Event(Exam0905 ex) {
		this.ex = ex;
	}
	
	@Override
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource() == ex.getJbtnConfirm()) {
			confirm();
		}
		
		if(ae.getSource() == ex.getJbtnDelete()) {
			delete();
		}
		
		if(ae.getSource() == ex.getJbtnEndProcess()) {
			end();
		}
	}
	
	public void confirm() {
		DefaultListModel<String> dlsStudent = new DefaultListModel<String>();
		JTextField num = ex.getJtfNum();
		JTextField name = ex.getJtfName();
		JTextField age = ex.getJtfAge();
		JTextField tel = ex.getJtfTel();
		
		dlsStudent.addElement(num.getText() + "," + name.getText()
		 + "," + age.getText() + "," + tel.getText());
		
		num.setText("");
		name.setText("");
		age.setText("");
		tel.setText("");
		
		num.requestFocus();
		
		ex.setDlm(dlsStudent);
	}
	
	public void delete() {
		
	}
	
	public void end() {
		ex.dispose();
	}

}
