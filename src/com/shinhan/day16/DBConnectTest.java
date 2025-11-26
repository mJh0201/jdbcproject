package com.shinhan.day16;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// JDBC인터페이스(java.sql에 들어있음)를 통해 애플리케이션과 오라클(데이터베이스)를 서로 연결할 수 있도록 한다.
// 데이터베이스를 변경해도 코드는 그대로 쓸 수 있게끔 한 것.

public class DBConnectTest {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// 1. 오라클이 제공하는 드라이버를 메모리에 로드
		// 2. Connection
		// 3. Statement
		// 4. SQL문 작성해서 DB에 보내고 결과를 받는다
		// 5. 자원 반납

		Class.forName("oracle.jdbc.driver.OracleDriver"); // 드라이버를 메모리에 올려라(빨간 밑줄이 길면 exception)
		System.out.println("1. 오라클이 제공하는 드라이버를 메모리에 로드");
		String url = "jdbc:oracle:thin:@localhost:1521:xe";
		String userid = "hr", password = "hr";
		Connection conn = DriverManager.getConnection(url, userid, password);
		System.out.println("2. Connection 성공 : " + conn); // conn = 주소
		String sql = "select * from employees where salary >= 7000";
		// 통로를 하나 만들어서(statement) sql 문장 보내주기
		Statement st = conn.createStatement(); // conn이 통로 하나 만들어줌
		System.out.println("3. Statement 통로 만들기");
		ResultSet rs = st.executeQuery(sql);
		System.out.println("4. Query 실행. ResultSet 받기");
		// rs있는지 물어보기(직원id - int)
		while (rs.next()) {
			//printf 활용해서 깔끔히 정리
			System.out.print(rs.getInt(1)); // 컬럼 순서
			System.out.printf(" %-20s", rs.getString("first_name")); //왼쪽 정렬
			System.out.printf("%6d\n", rs.getInt("salary")); //오른쪽 정렬
			
//			System.out.print("\t" + rs.getString("first_name")); // 컬럼 이름
//			System.out.println("\t" + rs.getInt("salary")); // 컬럼 이름
		}
		// 자원반납
		System.out.println("5. 자원 반납");
		rs.close();
		st.close();
		conn.close();
	}

}
