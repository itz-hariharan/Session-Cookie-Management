

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Register")
public class Register extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("name");
		String Dept=request.getParameter("dept");
		String em=request.getParameter("email");
		String Pass=request.getParameter("pass");
		String gen=request.getParameter("gender");
		String cour[]=request.getParameterValues("course");
		String Hobby=request.getParameter("hobbies");
		
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		
		out.print("<h1> Name:"+name+"</h1>");
		out.print("<h1> Department:"+Dept+"</h1>");
		out.print("<h1> Email:"+em+"</h1>");
		out.print("<h1> Password:"+Pass+"</h1>");
		out.println("<h1> Gender:"+gen+"</h1>");
		out.println("<h1> Courses:</h1>");
		for(String c:cour){
			out.println("<h1> "+ c +"</h1>");
		}
		out.println("<h1> Hobby:"+Hobby+"</h1>");
		}
}
