package login;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.DriverManager;


/**
 * Servlet implementation class RegServlet
 */
@WebServlet("/reg")
public class RegServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	public static String lOAD_DRIVER = "com.mysql.cj.jdbc.Driver";
	public static  String url = "jdbc:mysql://localhost:3306/userdb";
    public static  String username = "root";
    public static  String password = "Jayshreeram@123";
    Connection connection;


    /**
     * Default constructor. 
     */
    public RegServlet() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#init(ServletConfig)
	 */
    public void init(ServletConfig config) throws ServletException {
		try {
		 connection=DriverManager.getConnection(url,username,password);
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String fname = request.getParameter("fname");
		String lname = request.getParameter("lname");
		String uname = request.getParameter("uname");
		String pword = request.getParameter("pword");
		try{
		PreparedStatement ps=connection.prepareStatement("insert into uinfo(fname,lname,uname,pword) values(?,?,?,?)");
		ps.setString(1,fname);
		ps.setString(2,lname);
		ps.setString(3,uname);
		ps.setString(4,pword);
		ps.executeUpdate();
		
		PrintWriter pw=response.getWriter();
		pw.println("<html><body bgcolor=black text=white><center>");
		pw.println("<h2>registration successful...</h2>");
		pw.println("<a href=login.html>Login</a>");
		pw.println("</center></body></html>");
		

		}catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
