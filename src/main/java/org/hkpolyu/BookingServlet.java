package org.hkpolyu;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.sql.*;
import java.util.*;

import com.fasterxml.jackson.databind.*;

@WebServlet("/booking")
public class BookingServlet extends HttpServlet {

  ObjectMapper mapper = new ObjectMapper();

  protected void doGet(HttpServletRequest request,
      HttpServletResponse response)
      throws IOException {

    List<Map<String, Object>> list = new ArrayList<>();

    try {

      Connection conn = DBConnection.getConnection();

      Statement stmt = conn.createStatement();

      ResultSet rs = stmt.executeQuery("SELECT * FROM bookings");

      while (rs.next()) {

        Map<String, Object> row = new HashMap<>();

        row.put("id", rs.getInt("id"));
        row.put("room_id", rs.getInt("room_id"));
        row.put("guest_name", rs.getString("guest_name"));
        row.put("check_in", rs.getString("check_in"));
        row.put("check_out", rs.getString("check_out"));

        list.add(row);

      }

      conn.close();

    } catch (Exception e) {

      e.printStackTrace();

    }

    Map<String, Object> result = new HashMap<>();

    result.put("data", list);
    result.put("status", 200);
    result.put("message", "ok");

    response.setContentType("application/json");

    mapper.writeValue(response.getWriter(), result);

  }

  protected void doPost(HttpServletRequest request,
      HttpServletResponse response)
      throws IOException {

    JsonNode json = mapper.readTree(request.getInputStream());

    try {

      Connection conn = DBConnection.getConnection();

      PreparedStatement stmt = conn.prepareStatement(

          "INSERT INTO bookings(room_id,guest_name,check_in,check_out) VALUES (?,?,?,?)"

      );

      stmt.setInt(1, json.get("roomId").asInt());
      stmt.setString(2, json.get("guestName").asText());
      stmt.setString(3, json.get("checkIn").asText());
      stmt.setString(4, json.get("checkOut").asText());

      stmt.executeUpdate();

      conn.close();

    } catch (Exception e) {

      e.printStackTrace();

    }

  }

}
