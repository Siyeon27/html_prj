package day1117;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



public class Hello extends HttpServlet {
   protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
      response.setContentType("text/html;charset=UTF-8");
      PrintWriter out=response.getWriter();
      
      System.out.println(request + " "  +response);
      out.print("<!DOCTYPE html>");
      out.print("<html>");
      out.print("<head>");
      out.print("<title> Hello Servlet </title>");
      out.print("</head>");
      out.print("<body>");
      out.print("안녕 Servlet");
      out.print("</body>");
      out.print("</html>");
   }

}
