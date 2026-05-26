// EditStudentServlet.java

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

@WebServlet("/editStudent")

public class EditStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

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
                    con.prepareStatement(
                    "select * from students where id=?");

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                out.println("<html>");
                out.println("<body style='font-family:Arial;background:#0f122d;color:white;'>");

                out.println("<div style='width:400px;margin:auto;margin-top:50px;background:#1b1f4d;padding:20px;border-radius:10px;'>");

                out.println("<h2>Edit Student</h2>");

                out.println("<form action='updateStudent' method='post'>");

                out.println("<input type='hidden' name='id' value='"
                        + rs.getInt("id") + "'>");

                out.println("<input type='text' name='name' value='"
                        + rs.getString("name")
                        + "' style='width:100%;padding:10px;margin:10px 0;'>");

                out.println("<input type='text' name='email' value='"
                        + rs.getString("email")
                        + "' style='width:100%;padding:10px;margin:10px 0;'>");

                out.println("<input type='text' name='course' value='"
                        + rs.getString("course")
                        + "' style='width:100%;padding:10px;margin:10px 0;'>");

                out.println("<button type='submit' style='width:100%;padding:10px;background:#4CAF50;color:white;border:none;'>Update Student</button>");

                out.println("</form>");

                out.println("</div>");
                out.println("</body>");
                out.println("</html>");
            }

        } catch(Exception e) {

            out.println(e);
        }
    }
}