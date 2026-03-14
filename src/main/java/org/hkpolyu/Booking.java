// package org.hkpolyu;

// import java.sql.Statement;
// import java.io.IOException;

// import jakarta.servlet.*;
// import jakarta.servlet.http.*;
// import jakarta.servlet.annotation.*;

// import java.io.IOException;
// import java.sql.*;
// import java.util.*;
// import java.sql.Statement;
// import java.sql.ResultSet;
// import java.sql.Connection;

// import com.fasterxml.jackson.databind.*;

// public class Booking extends HttpServlet {
//   ObjectMapper mapper = new ObjectMapper();

//   protected void doPost(HttpServletRequest request,
//       HttpServletResponse response)
//       throws IOException {

//     JsonNode json = mapper.readTree(request.getInputStream());

//     String name = json.get("name").asText();
//     String room = json.get("room").asText();
//     String date = json.get("date").asText();
//     String time = json.get("time").asText();

//     try {

//       Connection conn = DBConnection.getConnection();
//       PreparedStatement stmt = conn
//           .prepareStatement("INSERT INTO bookings(name,room,booking_date,booking_time) VALUES (?,?,?,?)");

//       stmt.setString(1, name);
//       stmt.setString(2, room);
//       stmt.setString(3, date);
//       stmt.setString(4, time);

//       stmt.executeUpdate();

//       conn.close();

//     } catch (Exception e) {
//       // TODO: handle exception
//       e.printStackTrace();
//     }

//   }

//   protected void doGet(HttpServletRequest request,
//       HttpServletResponse response)
//       throws IOException {

//     List<Map<String, Object>> list = new ArrayList<>();

//     try {
//       Connection conn = DBConnection.getConnection();

//       Statement stmt = conn.createStatement();

//       ResultSet rs = stmt.executeQuery("SELECT * FROM bookings");

//       while (rs.next()) {
//         Map<String, Object> row = new HashMap<>();

//         row.put("id", rs.getInt("id"));
//         row.put("name", rs.getString("name"));
//         row.put("room", rs.getString("room"));
//         row.put("booking_date", rs.getString("booking_date"));
//         row.put("booking_time", rs.getString("booking_time"));

//         list.add(row);

//       }

//       conn.close();
//     } catch (Exception e) {
//       // TODO: handle exception
//       e.printStackTrace();
//     }
//     response.setContentType("application/json");

//     mapper.writeValue(response.getWriter(), list);
//   }

// }
