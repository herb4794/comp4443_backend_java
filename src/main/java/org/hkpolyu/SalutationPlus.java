package org.hkpolyu;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebServlet("/salutationplus")
public class SalutationPlus extends HttpServlet {

  protected void doPost(HttpServletRequest request,
      HttpServletResponse response)
      throws ServletException, IOException {

    response.setContentType("application/json");

    ObjectMapper mapper = new ObjectMapper();

    // NOTE: read JSON dynamically
    JsonNode json = mapper.readTree(request.getInputStream());
    // get values
    String name = json.path("name").asText();
    int age = json.path("age").asInt();
    String gender = json.path("gender").asText();

    // cities array
    JsonNode citiesNode = json.path("cities");

    StringBuilder citiesBuilder = new StringBuilder();

    if (citiesNode.isArray()) {

      for (JsonNode city : citiesNode) {

        citiesBuilder.append(city.asText()).append(",");

      }

    }
    String cities = citiesBuilder.toString();

    try {

      Connection conn = DBConnection.getConnection();

      PreparedStatement stmt = conn.prepareStatement(
          "INSERT INTO users(name, age, gender, cities) VALUES (?, ?, ?, ?)");

      stmt.setString(1, name);
      stmt.setInt(2, age);
      stmt.setString(3, gender);
      stmt.setString(4, cities);

      stmt.executeUpdate();

      stmt.close();
      conn.close();

    } catch (Exception e) {

      e.printStackTrace();

    }
    mapper.writeValue(response.getWriter(), json);
  }
}
