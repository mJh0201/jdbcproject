package com.shinhan.dept2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.shinhan.util.DBUtil;


//MVC2모델

public class DeptService {
	
	private DeptDAO deptDAO = new DeptDAO();
	
	public String delete(int deptid) {
		return deptDAO.delete(deptid);
	}
	
	public String update(DeptDTO dept) {
		return deptDAO.update(dept);
	}
	
	public String insert(DeptDTO dept) {
		return deptDAO.insert(dept);
	}
	
	public DeptDTO selectById(int deptid) {
		return deptDAO.selectById(deptid);
	}
	
	public List<DeptDTO> selectAll() {
		return deptDAO.selectAll();
	}

}
