package day0828;

import javax.swing.JOptionPane;

public class RunWork0827 {
	private Work0827 work;
	
	public RunWork0827() {
		work = new Work0827();
	}
	
	public void dateFormat() {
		String nCode = JOptionPane.showInputDialog("국가코드를 입력\n0-한국,1-독일,2-미국,3-일본");
		System.out.println(work.dateFormat(Integer.parseInt(nCode)));
	}
	
	public void backUpFile() {
		
	}
	
	public static void main(String[] args) {
		RunWork0827 rw = new RunWork0827();
		
		rw.dateFormat();
		rw.backUpFile();
	}//main
}//class
