package org.hkpolyu;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;

@WebServlet("/Cookie")
public class CookieServlet extends HttpServlet {

  protected void doGet(HttpServletRequest req,
      HttpServletResponse res)
      throws ServletException, IOException {

    res.setContentType("text/html");
    PrintWriter out = res.getWriter();

    // 1️⃣ create cookie
    Cookie myCookie = new Cookie("username", "Dorothy");

    // cookie lifespan = 1 hour
    myCookie.setMaxAge(3600);

    // add cookie to response
    res.addCookie(myCookie);

    out.println("<h3>Cookie created: username = Dorothy</h3>");

    // 2️⃣ read cookies
    Cookie[] cookies = req.getCookies();

    HashMap<String, String> cookieMap = new HashMap<>();

    if (cookies != null) {

      for (int i = 0; i < cookies.length; i++) {

        cookieMap.put(
            cookies[i].getName(),
            cookies[i].getValue());
      }

    }

    out.println("<h3>Cookies stored in browser:</h3>");

    for (String key : cookieMap.keySet()) {

      out.println(key + " : " + cookieMap.get(key) + "<br>");

    }
  }

}
