package com.shinhan.emp;

import java.sql.Date;
import java.util.List;
import java.util.Map;

//controller -> 요청 보내기 -> service에서 받기 -> DAO
//							<-					<-
public class EmpService {

	// DAO를 불러야하니까 만들어줘야한다
	EmpDAO empDAO = new EmpDAO();

	public List<EmpDTO> selectByCondition(int deptId, String jobId, double salary, Date hdate) {
		return empDAO.selectByCondition(deptId, jobId, salary, hdate);
	}

	// 특정 부서 직원 조회
	public List<EmpDTO> selectByDept(int deptId) {
		return empDAO.selectByDept(deptId);
	}

	// 특정 직원 조회
	public EmpDTO selectById(int empid) {
		return empDAO.selectById(empid);
	};

	// 모든 직원 조회(조건 없음 리턴 있음)
	public List<EmpDTO> selectAll() {
		return empDAO.selectAll();
	}

	//받은 emp DAO한테 넘기기
	//삽입하기
	public String insertService(EmpDTO emp) {
		return empDAO.insert(emp);
	}
	//특정 직원 삽입하기
	public String insertService2(EmpDTO emp) {
		return empDAO.insert2(emp);
	}

	//수정하기
	public String updateService(EmpDTO emp) {
		// TODO Auto-generated method stub
		return empDAO.update(emp);
	}

	public String deleteService(int empId) {
		return empDAO.delete(empId);
	}

	public Map<String, Object> sp_call(int empId, int salary){
		return empDAO.sp_call(empId, salary);
	}


}
