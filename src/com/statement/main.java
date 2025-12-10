package com.statement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class main {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DbUtil.getConnection();
		System.out.println("connected");
		String sql="{call studentid(?,?)}";

		CallableStatement cs=con.prepareCall(sql);
		cs.setInt(1 ,2);
		cs.execute();
		System.out.println(cs.getString(2));
		
		
//		cs.setInt(1,1);
//		cs.setString(2,"John");
//		cs.setInt(3, 80);
//
//	ResultSet rs=cs.executeQuery();
//			if(rs.next()) {
//				
//				System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getInt(3));
//		
//			
//		}
		
		
//		String sql="{call empId(?,?)}";
//		
		///Stored Procedure
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter id");
//		int a=sc.nextInt();
//		cs.setInt(1,a);
//		System.out.println("Enter age");
//		int age=sc.nextInt();
//		cs.setInt(2,age);
//		
////		System.out.println("Enter name");
////		String name=sc.next();
////		cs.setString(2,name);
////
//		
//		
//		if(cs.execute()) {
//		ResultSet rs = cs.executeQuery();
//		while(rs.next()) {
//			
//			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3));
//		}
//			
//		}
//		sc.close();
//		con.close();
		
		
		//		
		//		Statement st=con.createStatement();
		////		String q ="insert into studentslist values(2,'joe','joe123')";
		////		System.out.println(st.executeUpdate(q));
		////		
//		String q ="""
//				
//			insert into studentslist values(3,'joseph','joseph123'),
//                   (4,'jenny','jenny123'),
//                   (5,'bunty','bunty123')
//                      """;
//		System.out.println(st.executeUpdate(q));
//		
//		
//		
		
		
//		//execute query (String sql);->select
//		ResultSet rs=st.executeQuery("SELECT * FROM STUDENTSLIST");
//		//
//		while(rs.next()) {
//			System.out.println(rs.getString(2));
//			System.out.println(rs.getInt(1));
//			System.out.println(rs.getString(3));
		
		//}
		//PreparedStatements
//PreparedStatement ps=con.prepareStatement("insert into studentslist values(?,?,?)");
//		
////		ps.setInt(1, 6);
////		ps.setString(2, "kali");
////		ps.setString(3,"kali123");
////		System.out.println(ps);
////		
////		ps.execute();
////		
//Scanner sc=new Scanner(System.in);
//boolean running=true;  
//while(running) {
//	System.out.println("Enter id:");
//	int a=sc.nextInt();
//	ps.setInt(1, a);
//	System.out.println("Enter name:");
//	String b=sc.nextLine();
//	ps.setString(2, b);
//	System.out.println("Enter password:");
//	String c=sc.nextLine();
//	ps.setString(3, c);
//	int rows =ps.executeUpdate();
//	String stop=sc.next();
//	System.out.println("If you want to stop,please Type-->'Stop'////");
//	System.out.println(rows);
//		if(stop.equals("stop")) {
//		running =false;
//		System.out.println("stopped");
//	} 
//}
//sc.close();
//ps.close();
//con.close();
//boolean running = true;
//while (running) {
//    System.out.print("Enter id: ");
//    while (!sc.hasNextInt()) {
//        System.out.print("Please enter a valid integer id: ");
//        sc.next(); // discard invalid token
//    }
//    int a = sc.nextInt();
//    sc.nextLine(); // consume leftover newline from nextInt()
//
//    System.out.print("Enter name: ");
//    String b = sc.nextLine();
//
//    System.out.print("Enter password: ");
//    String c = sc.nextLine();
//
//    // set parameters and execute
//    ps.setInt(1, a);
//    ps.setString(2, b);
//    ps.setString(3, c);
//
//    int rows = ps.executeUpdate();
//    System.out.println("Rows inserted: " + rows);
//
//    // prompt to stop
//    System.out.print("Type 'stop' to exit, or press Enter to continue: ");
//    String stop = sc.nextLine(); // read the whole line
//
//    if (stop.equalsIgnoreCase("stop")) {
//        running = false;
//        System.out.println("Stopped.");
//
//		
//		
//		
//		
//		
//		
//	
//
//	}
//
//}
	}
}


