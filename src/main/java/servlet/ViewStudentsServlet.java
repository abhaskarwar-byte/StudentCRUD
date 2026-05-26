// ViewStudentsServlet.java

package servlet;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/viewStudents")

public class ViewStudentsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<body style='font-family:Arial;background:#0f122d;color:white;'>");

        out.println("<h1 style='text-align:center;'>Student Records</h1>");

        out.println("<table border='1' style='width:80%;margin:auto;border-collapse:collapse;text-align:center;'>");

        out.println("<tr style='background:#4CAF50;'>");
        out.println("<th>ID</th>");
        out.println("<th>Name</th>");
        out.println("<th>Email</th>");
        out.println("<th>Course</th>");
        out.println("<th>Action</th>");
        out.println("</tr>");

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

            PreparedStatement ps =
                    con.prepareStatement("select * from students");

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                out.println("<tr>");

                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("<td>" + rs.getString("course") + "</td>");

                out.println("<td>");

                out.println("<a href='editStudent?id="
                        + rs.getInt("id") + "'>");

                out.println("<button style='background:orange;color:white;border:none;padding:8px;'>Edit</button>");

                out.println("</a>");

                out.println("&nbsp;");

                out.println("<a href='deleteStudent?id="
                        + rs.getInt("id") + "'>");

                out.println("<button style='background:red;color:white;border:none;padding:8px;'>Delete</button>");

                out.println("</a>");

                out.println("</td>");

                out.println("</tr>");
            }

            out.println("</table>");

        } catch(Exception e) {

            out.println(e);
        }

        out.println("</body>");
        out.println("</html>");
    }
}