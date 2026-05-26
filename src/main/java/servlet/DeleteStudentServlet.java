// DeleteStudentServlet.java

package servlet;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Properties;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/deleteStudent")

public class DeleteStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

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
                    "delete from students where id=?");

            ps.setInt(1, id);

            ps.executeUpdate();

            response.sendRedirect("viewStudents");

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}