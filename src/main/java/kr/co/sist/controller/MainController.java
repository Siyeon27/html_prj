package kr.co.sist.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import kr.co.sist.action.Action;
import kr.co.sist.action.MainAction;
import kr.co.sist.dept.DeptAction;
import kr.co.sist.emp.EmpAction;

public class MainController extends HttpServlet {
	private static Map<String, Action> siteMap;
	
	static { //클래스를 실행하면 자동으로 호출되는 static 영역
		siteMap = new HashMap<String, Action>();
		
		siteMap.put("M001", new MainAction());//index 화면으로 이동
		siteMap.put("D001", new DeptAction());//모든 부서 조회 화면으로 이동
		siteMap.put("E001", new EmpAction());//부서에 속한 사원 조회 화면으로 이동
	}//static
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}//doGet
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		String cmd = request.getParameter("cmd");
		
		if(!siteMap.containsKey(cmd)) {
			cmd = "M001";
		}//end if
		
		//입력 키로 action을 찾고
		Action action = siteMap.get(cmd);
		
		//action의 method를 호출
		action.execute(request, response); //web parameter 처리, 관계 유지
		
		String url = action.viewPage() + ".jsp";//viewPage 명
		boolean fowardFlag = action.isForward();//이동 방식
		
		moveUrl(request, response, url, fowardFlag);
	}//doPost
	
	public void moveUrl(HttpServletRequest request, HttpServletResponse response, String url, boolean forwardFlag) throws ServletException, IOException {
		if(forwardFlag) {
			RequestDispatcher rd = request.getRequestDispatcher(url);
			
			rd.forward(request, response);
		} else {
			response.sendRedirect(url);
		}//end else
	}//moveUrl
}//class
