package org.hkpolyu;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

  public static Connection getConnection() {

    try {

      Class.forName("com.mysql.cj.jdbc.Driver");

      return DriverManager.getConnection(
          "jdbc:mysql://localhost:3306/comp4442",
          "root",
          "");

    } catch (Exception e) {

      e.printStackTrace();
      return null;

    }
  }
}
