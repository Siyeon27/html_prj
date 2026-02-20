package kr.co.sist.action;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public interface Action {
	/**
	 * web parameter, 관계유지객체 사용
	 * @param request
	 * @param response
	 * @throws IOException
	 * @throws ServletException
	 */
	public void execute(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException;
	
	/**
	 * view 페이지명을 반환
	 * @return
	 */
	public String viewPage();
	
	/**
	 * view 페이지로 이동하는 이동방식을 설정
	 * @return
	 */
	public boolean isForward();
}
