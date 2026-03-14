package org.hkpolyu;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

import com.fasterxml.jackson.databind.ObjectMapper;

@WebServlet("/salutation")

public class Salutation extends HttpServlet {

  protected void doPost(HttpServletRequest request,

      HttpServletResponse response)
      throws ServletException, IOException {

    response.setContentType("application/json");

    User user = new User("lawrence", 20);

    ObjectMapper mapper = new ObjectMapper();

    mapper.writeValue(response.getWriter(), user);
    response.getWriter().println("testing");

  }

  protected void doGet(HttpServletRequest request,
      HttpServletResponse response)
      throws ServletException, IOException {

    response.setContentType("text/html");
    response.getWriter().println("testing for get request .");

  }
}
