package AdditionNumbers;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AdditionOfTwo")
public class AdditionOfTwo extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public AdditionOfTwo() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter pw = response.getWriter();

        int a = 11;
        int b = 22;
        int sum = a + b;

        pw.println("<h1>Addition of Two Numbers</h1>");
        pw.println("<h2>First Number : " + a + "</h2>");
        pw.println("<h2>Second Number : " + b + "</h2>");
        pw.println("<h2>Sum = " + sum + "</h2>");

        // New line added for second commit
        pw.println("<h3>GitHub Second Commit</h3>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);

        // Test
        // Test
    }
}