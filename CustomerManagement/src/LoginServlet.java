

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		String email=request.getParameter("name");
		String username=email.substring(0,email.indexOf("@"));
		String pass=request.getParameter("pass");
		if(username.equalsIgnoreCase("administrator")){
			request.setAttribute("username", username);
			RequestDispatcher rd=request.getRequestDispatcher("Admin.jsp");
			rd.forward(request, response);
		}
		else{
			// Session Creation
			
			/*HttpSession session=request.getSession();
			session.setAttribute("User", username);*/
			
			//---Cooke Creation
			
			Cookie c = new Cookie("user",username);
			response.addCookie(c);
			RequestDispatcher rd=request.getRequestDispatcher("User.jsp");
			rd.forward(request, response);
		}
	}

}
