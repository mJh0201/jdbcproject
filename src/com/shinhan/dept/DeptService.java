package com.shinhan.dept;

import java.util.List;

public class DeptService {
	
	//-1 DAO 호출
	DeptDAO deptDAO = new DeptDAO();
	
	//-2 조회(전체)
	public List<DeptDTO> selectAll(){
		return deptDAO.selectAll();
	}
	
	//-2.2 아이디 기준 조회
	public DeptDTO selectById(int deptId) {
		return deptDAO.selectById(deptId);
	}
	
	//-3 삽입
	public String insert(DeptDTO dept) {
		return deptDAO.insert(dept);
	}
	
	//-3.2 필수 값만 삽입
	public String mustInsert(DeptDTO dept) {
		return deptDAO.mustInsert(dept);
	}
	
	//-4 수정
	public String update (DeptDTO dept) {
		return deptDAO.update(dept);
	}

}
