package org.hkpolyu;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/hello")
public class HelloWorld extends HttpServlet {


  protected void doGet(HttpServletRequest request,

      HttpServletResponse response)
      throws ServletException, IOException {

    response.setContentType("text/html");
    response.getWriter().println("Hello from Maven +fefef TomEE fuck you!");
  }
}
