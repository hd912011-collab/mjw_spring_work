package org.mjw.sdemo1;

import java.io.*;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.mjw.sdemo1.Sample.Sample;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello World!";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        System.out.println("테스트");

        Sample sample = new Sample();
        sample.setName("홍길동");
        sample.setAge(23);
        sample.setGender("남자");

        // Hello
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>" + message + "</h1>");
        out.println("<h1>" + sample + "</h1>");
        out.println("</body></html>");
    }

    public void destroy() {
    }
}