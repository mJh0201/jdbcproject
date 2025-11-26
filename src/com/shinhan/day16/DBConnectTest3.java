package com.shinhan.day16;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;
import java.util.Scanner;

import com.shinhan.util.DBUtil;

public class DBConnectTest3 {
	
	//공통변수, static 함수니까 
//	static Connection conn;
//	static Statement st;
//	static ResultSet rs;
	
	public static void main(String[] args) {
		
		//Util파일로 옮김
		Connection conn = DBUtil.dbConnect(); //db를 연결
		Statement st = null;
		ResultSet rs = null;
		
		//사용자에게 입력받기
		Scanner sc = new Scanner(System.in);
		System.out.println("조회할 이름 >> ");
		String name = sc.next();
		
		//사용할 sql
		String sql = 
				 " select employee_id, first_name, hire_date, salary, commission_pct"
				+" from employees"
				+" where first_name like '%" + name + "%'";
		//또는 가변 부분 외엔 """ """로 막고, sql += "'%" + name + "%'";로 추가해줘도 됨.
		
		try {
			st = conn.createStatement();
			rs = st.executeQuery(sql);
			//읽는동안 돌기
			while(rs.next()) {
				int empid = rs.getInt(1);
				String fname = rs.getString(2);
				Date hdate = rs.getDate(3);
				double sal = rs.getDouble(4);
				double comm = rs.getDouble(5);
				System.out.printf("%d %s %s %f %f\n", empid, fname, hdate, sal, comm);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
								
		DBUtil.dbDisconnect(conn, st, rs); //db를 해제
		
		// db연결 -> sql실행 -> da해제
//		dbConnect();
//		sqlExecute();
//		dbDisconnect();
	}


//	private static void dbConnect() {
//		
//		//properties
//		Properties pro = new Properties();
//		InputStream is = DBConnectTest3.class.getResourceAsStream("./util/oracleDB.properties");
//		
////		String url = "";
////		String id = "";
////		String password = "";
//		
//		//1. 드라이버 올리기 (패키지이름.드라이버이름) 후 try-catch 넣기
//		try {
//			pro.load(is); 
//			//collection의 properties
//			String url = pro.getProperty("url");
//			String id = pro.getProperty("username");
//			String password = pro.getProperty("password");
//			Class.forName("oracle.jdbc.OracleDriver");
//			conn = DriverManager.getConnection(url, id, password);
//		} catch (ClassNotFoundException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//	}
//
//
//	private static void dbConnect2() {
//		Properties pro = new Properties(); //1
//		//경로는 현재 클래스를 기준으로 해야함
//		String path = "./util/oracleDB.properties"; //2
//		InputStream is = DBConnectTest3.class.getResourceAsStream(path); 
//		try {
//			pro.load(is); //3
//			String driver = pro.getProperty("driver"); //4
//			String url = pro.getProperty("url");
//			String id = pro.getProperty("username");
//			String password = pro.getProperty("password");
//			conn = DriverManager.getConnection(url, id, password); //5
//			//드라이버를 올려라
//			Class.forName(driver);
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (ClassNotFoundException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//	}
//	
//	private static void dbDisconnect() {
//		try {
//			if(rs != null) rs.close();
//			if(st != null) st.close();
//			if(conn != null) conn.close();
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	}
	
	
}
