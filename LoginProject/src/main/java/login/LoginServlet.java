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
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.DriverManager;



@WebServlet("/Login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	public static String lOAD_DRIVER = "com.mysql.cj.jdbc.Driver";
	public static  String url = "jdbc:mysql://localhost:3306/userdb";
    public static  String username = "root";
    public static  String password = "Jayshreeram@123";
    Connection connection;

   
    public LoginServlet() {
     super();
     }

	
	public void init(ServletConfig config) throws ServletException {
		try {
		 connection = DriverManager.getConnection(url,username,password);
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String uname=request.getParameter("uname");
		String pword=request.getParameter("pword");
		try {
		PreparedStatement ps=connection.prepareStatement("SELECT * FROM uinfo WHERE uname=? AND pword=?");
	
		ps.setString(1, uname);
        ps.setString(2, pword);
        
        ResultSet rs=ps.executeQuery();
		
		
		PrintWriter pw = response.getWriter();
		pw.println("<html><body bgcolor=black text=white><center>");
		if(rs.next()) {
			pw.println("<h2>welcome : "+uname+"</h2>");
		}
		else {
			pw.println("<h2>User not Valid</h2>");
		}
		pw.println("</center></body></html>");
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
