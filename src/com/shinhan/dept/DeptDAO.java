package com.shinhan.dept;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.shinhan.util.DBUtil;

import lombok.val;

public class DeptDAO {
	
	//-1. 모든 부서정보 조회
	public List<DeptDTO> selectAll(){
		List<DeptDTO> deptList = new ArrayList<>();
		Connection conn = null;
		Statement st = null; // 리턴만 있기 때문에 Statement 써도 괜찮다?
		ResultSet rs = null; // 리턴이 필요하기 때문에 써주기
		
		String sql = """
				select * from departments
				""";
		try {
			conn = DBUtil.dbConnect();
			st = conn.createStatement();
			rs = st.executeQuery(sql);
			while(rs.next()) {
				DeptDTO dept = makeDept(rs); //??
				deptList.add(dept);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return deptList;	
	}
	//-1.2 id 기준 특정 직원 조회
	public DeptDTO selectById(int deptId) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = """
				select * from departments where DEPARTMENT_ID = ?
				""";
		DeptDTO deptDTO = null; //??
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setInt(1, deptId);
			rs = st.executeQuery();
			while(rs.next()) {
				deptDTO = makeDept(rs); //???
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		return deptDTO;
	}
	//-2. 삽입
	public String insert(DeptDTO dept) {
		String message = null; //?? 뒤에까지 안갈 수도 있어서 여기다 쓰나? 아무것도 입력 안하는 경우에
		Connection conn = null;
		PreparedStatement st = null;
		String sql = """
				insert into departments (
				DEPARTMENT_ID
				, DEPARTMENT_NAME
				, MANAGER_ID
				, LOCATION_ID
				) values (?, ?, ?, ?)
				""";
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			
			st.setInt(1, dept.getDepartment_id());
			st.setString(2, dept.getDepartment_name());
			st.setInt(3, dept.getManager_id());
			st.setInt(4, dept.getLocation_id());
			
			int result = st.executeUpdate(); //??몇 건 수정되었습니다 이런거 표시해주려고?
			message = result + "건 입력";
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, null); //insert는 result 필요없어서 안쓴다?
		}
		return message;
	}
	
	//-2.2 필수 입력만 삽입
	public String mustInsert(DeptDTO dept) {
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
//		String sql = """
//				insert into departments (
//				DEPARTMENT_ID
//				, DEPARTMENT_NAME
//				, MANAGER_ID
//				, LOCATION_ID ) values (?, ?, ?, ?)
//				""";
		String sql = """
				insert into departments (
				DEPARTMENT_ID
				, DEPARTMENT_NAME ) values (?, ?)
				""";
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			st.setInt(1, dept.getDepartment_id());
			st.setString(2, dept.getDepartment_name());
//			st.setInt(3, dept.getManager_id());
//			st.setInt(4, dept.getLocation_id());
			
			int result = st.executeUpdate();
			message = result + "건 입력";
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, null);
		}
		return message;
	}
	
	//-3. 수정
	public String update (DeptDTO dept) {
		String message = null; //?? 안써도 되나?
		Connection conn = null;
		PreparedStatement st = null;
		
		StringBuffer sb = new StringBuffer("update departments set "); //업데이트 할 때 불러줄 문장저장?
		List<Object> value = new ArrayList<Object>();
		//DEPARTMENT_ID를 기준으로 잡고 수정하므로
		makeStringBuffer(dept.getDepartment_name(), "DEPARTMENT_NAME", sb, value);
		makeStringBuffer(dept.getManager_id(), "MANAGER_ID", sb, value);
		makeStringBuffer(dept.getLocation_id(), "LOCATION_ID", sb, value);
		
		//마지막에 들어갈 , 지워주기
		sb.deleteCharAt(sb.length()-1); //배열의 마지막값이니까 -1
		sb.append(" where DEPARTMENT_ID = ? "); // 그럼 ; 닫아주는건 어디서 해주는거징
		System.out.println(sb.toString());
		String sql = sb.toString();
		if(value.size() == 0) return "수정할 데이터가 없습니다.";
		
		//입력 값 받아 DB에 넣기
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql);
			int i = 0;
			for(i = 0; i<value.size(); i++) {
				//들어온 값 만큼 반복
				st.setObject(i+1, value.get(i)); //수정 할 데이터 받은 거
			}
			//##여기 이해 필요##
			st.setObject(i+1, dept.getDepartment_id()); //department_id값에 있는 값 주기?? 위에랑 뭐가 다른지
			int result = st.executeUpdate();
			message = result + "건 수정";
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, null);
		}
		return message;
	}
	private void makeStringBuffer(Object data, String colName, StringBuffer sb, List<Object> value) {
		// 수정할 때 이거 왜 쓰더라??
		if(data!="" && data!=null) {
			sb.append(colName + "= ?,"); //입력ㅇㅣ 없거나 null이 아니면 입력값 추가해주는건가??
			value.add(data); //어떤 값이 들어갔는지 저장 (이거 왜 해줬지)
		}
		
	}
	private DeptDTO makeDept(ResultSet rs) throws SQLException {
		// 테이블 그대로 SET
		DeptDTO dept = new DeptDTO();
		dept.setDepartment_id(rs.getInt("DEPARTMENT_ID"));
		dept.setDepartment_name(rs.getString("DEPARTMENT_NAME"));
		dept.setManager_id(rs.getInt("MANAGER_ID"));
		dept.setLocation_id(rs.getInt("LOCATION_ID"));
		return dept;
	}

}
