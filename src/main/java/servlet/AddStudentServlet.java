// AddStudentServlet.java

package servlet;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Properties;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/addStudent")

public class AddStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Properties prop = new Properties();

            InputStream input =
            getServletContext()
            .getResourceAsStream("/WEB-INF/db.properties");

            prop.load(input);

            String url = prop.getProperty("db.url");
            String username = prop.getProperty("db.username");
            String password = prop.getProperty("db.password");

            Connection con =
            DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement(
                    "insert into students(name,email,course) values(?,?,?)");

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, course);

            ps.executeUpdate();

            response.setContentType("text/html");

            PrintWriter out = response.getWriter();

            out.println("<h2>Student Added Successfully!</h2>");

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}