package com.shinhan.dept2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.shinhan.util.DBUtil;

//departments 테이블의 CRUD작성 
public class DeptDAO {

	private static final String SQL_SELECT = "select * from departments";
	private static final String SQL_SELECT_BY_ID = "select * from departments where department_id=?";
	private static final String SQL_INSERT = "insert into departments values(?,?,?,?)";
	private static final String SQL_UPDATE = "update departments set "
			+ "department_name=?,location_id=?,manager_id=?  where department_id=?";
	private static final String SQL_DELETE = "delete from departments where department_id=?";
	
	public String delete(int deptid) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String message = null;
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(SQL_DELETE);
			st.setInt(1, deptid);
		 
			int result = st.executeUpdate();
			message = result + "건 삭제";
		} catch (SQLException e) {
			message = e.getMessage();
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		
		return message;
	}
	
	
	public String update(DeptDTO dept) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String message = null;
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(SQL_UPDATE);
			st.setInt(4, dept.getDepartment_id());
			st.setString(1, dept.getDepartment_name());
			st.setInt(3, dept.getManager_id());
			st.setInt(2, dept.getLocation_id());
			int result = st.executeUpdate();
			message = result + "건 수정";
		} catch (SQLException e) {
			message = e.getMessage();
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		
		return message;
	}
	
	
	public String insert(DeptDTO dept) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String message = null;
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(SQL_INSERT);
			st.setInt(1, dept.getDepartment_id());
			st.setString(2, dept.getDepartment_name());
			st.setInt(3, dept.getManager_id());
			st.setInt(4, dept.getLocation_id());
			int result = st.executeUpdate();
			message = result + "건 입력";
		} catch (SQLException e) {
			message = e.getMessage();
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		
		return message;
	}
	
	public DeptDTO selectById(int deptid) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		DeptDTO dept = null;
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(SQL_SELECT_BY_ID);
			st.setInt(1, deptid);
			rs = st.executeQuery();
			while(rs.next()) {
				dept = makeDept(rs);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}
		
		return dept;
	}
	
	public List<DeptDTO> selectAll() {
		List<DeptDTO> deptList = new ArrayList<DeptDTO>();
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(SQL_SELECT);
			rs = st.executeQuery();
			while(rs.next()) {
				DeptDTO dept = makeDept(rs);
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

	private DeptDTO makeDept(ResultSet rs) throws SQLException {
		DeptDTO dept = new DeptDTO();
		dept.setDepartment_id(rs.getInt(1));
		dept.setDepartment_name(rs.getString(2));
		dept.setManager_id(rs.getInt(3));
		dept.setLocation_id(rs.getInt(4));
		 
		return dept;
	}
	
	 
	
}


