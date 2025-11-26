package com.shinhan.day16;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.shinhan.util.DBUtil;

public class DBConnectTest4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Connection conn = DBUtil.dbConnect();
		PreparedStatement st = null;
		ResultSet rs  = null;
		
		System.out.print("급여(이상) >> ");
		int salary = sc.nextInt();
		
		//바인딩 변수(?) 활용 -> statement는 ?를 지워버리니까? statement를 상속받은 preparedstatement를 쓴다.
		String sql = """
				select employee_id, first_name, hire_date, salary, commission_pct
				from employees
				where salary >= ?
								""";
		//statement 만들기 -> st = conn.prepareStatement(sql); 후 예외처리
		try {
			st = conn.prepareStatement(sql);
			// 1번째 ? 에 salary 넣어줘
			st.setInt(1, salary);
			//sql 실행해줘
			rs = st.executeQuery();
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
		DBUtil.dbDisconnect(conn, st, rs);
	}

}
