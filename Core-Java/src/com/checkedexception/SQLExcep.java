package com.checkedexception;
import java.sql.*;

public class SQLExcep {

	public static void main(String[] args) {
		
		try {
            throw new SQLException("Database connection failed!");
        } catch (SQLException e) {
            System.out.println("Caught SQLException: " + e.getMessage());
        }
		
	}

}
