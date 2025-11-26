package com.shinhan.emp;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.shinhan.util.DBUtil;

/**
 * DAO Data Access Object : Service에서 요청 받아서 DB에 요청 보내고 받은 것은 Service에 응답
 **/

public class EmpDAO {

	public Map<String, Object> sp_call(int empId, int salary) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		Connection conn = null;
		CallableStatement st = null;
		String sql = "{call sp_1(?,?,?)}";
		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareCall(sql);
			// 물음표 처리
			st.setInt(1, empId); // in만 있고
			st.registerOutParameter(2, Types.VARCHAR);// out만있고
			st.setInt(3, salary); // in,out둘 다 있고
			st.registerOutParameter(3, Types.INTEGER);
			// resultSet이 오면 true, 업데이트count나 결과 없음
			//테스트
//			boolean isOk = st.execute();
//			System.out.println(isOk ? "return결과있음" : "no result");

			// get으로 얻어주기 -out만들기?
			String job = st.getString(2);
			Integer sal = st.getInt(3); // map에 넣어야 하니까 int대신 integer

			resultMap.put("job_id", job);
			resultMap.put("salary", sal);

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, null);
		}
		
		return resultMap;

	}

	// 모든 직원 조회(조건 없음 리턴 있음)
	public List<EmpDTO> selectAll() {

		List<EmpDTO> empList = new ArrayList<>();

		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;

		String sql = """
					select * from employees
				""";

		try {
			conn = DBUtil.dbConnect();
			st = conn.createStatement(); // 통로 : try-catch
			rs = st.executeQuery(sql);
			while (rs.next()) {
				EmpDTO emp = makeEmp(rs);
				empList.add(emp);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}

		return empList;
	}

	// 특정 직원 조회 1건
	public EmpDTO selectById(int empid) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		String sql = """
					select * from employees where employee_id =?
				""";
		EmpDTO emp = null;

		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql); // 통로 : try-catch
			st.setInt(1, empid); // ? 알려주기
			rs = st.executeQuery();
			while (rs.next()) {
				emp = makeEmp(rs);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}

		return emp;
	}

	// 특정 부서 직원 조회
	public List<EmpDTO> selectByDept(int deptId) {

		List<EmpDTO> empList = new ArrayList<>();

		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		String sql = """
					select * from employees where department_id = ?
				""";

		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql); // 통로 : try-catch
			st.setInt(1, deptId);
			rs = st.executeQuery();
			while (rs.next()) {
				EmpDTO emp = makeEmp(rs);
				empList.add(emp);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}

		return empList;
	}

	// 특정 부서 + 직책(job_id) + 급여(이상) + 입사일(이후) 직원조회
	public List<EmpDTO> selectByCondition(int deptId, String jobId, double salary, Date hdate) {

		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		String sql = """
					select * from employees where department_id = ? and job_id = ? and salary >= ? and hire_date >= ?
				""";

		List<EmpDTO> empList = new ArrayList<EmpDTO>();

		try {
			conn = DBUtil.dbConnect();
			st = conn.prepareStatement(sql); // 통로 : try-catch
			st.setInt(1, deptId);
			st.setString(2, jobId);
			st.setDouble(3, salary);
			st.setDate(4, hdate);
			rs = st.executeQuery();
			while (rs.next()) {
				EmpDTO emp = makeEmp(rs);
				empList.add(emp);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, rs);
		}

		return empList;
	}

	// 삽입
	public String insert(EmpDTO emp) {
		// ###resultSet이 왜 필요없는지 다시 듣기(결과 세트니까 select에서만 쓴다)
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		String sql = """
				insert into employees(
				EMPLOYEE_ID
				, FIRST_NAME
				, LAST_NAME
				, EMAIL
				, PHONE_NUMBER
				, HIRE_DATE
				, JOB_ID
				, SALARY
				, COMMISSION_PCT
				, MANAGER_ID
				, DEPARTMENT_ID ) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
				""";
		try {
			conn = DBUtil.dbConnect();

			st = conn.prepareStatement(sql);
			st.setInt(1, emp.getEmployee_id());
			st.setString(2, emp.getFirst_name());
			st.setString(3, emp.getLast_name());
			st.setString(4, emp.getEmail());
			st.setString(5, emp.getPhone_number());
			st.setDate(6, emp.getHire_date());
			st.setString(7, emp.getJob_id());
			st.setObject(8, emp.getSalary());
//			숫자타입 언박싱 때문에 null 값 문제 -> object/wrapper클래스로 변형
//			st.setDouble(8, emp.getSalary()==null?0:emp.getSalary());
//			null => null.doubleValue();
			st.setObject(9, emp.getCommission_pct());
			st.setObject(10, emp.getManager_id());
			st.setObject(11, emp.getDepartment_id());
			// result = 영향을 받은 건수 (1이 들어오면 insert 성공)
			int result = st.executeUpdate(); // insert, delete, update 기능은 executeUpdate()
			message = result + "건 입력";
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// rs 없으니까 null로 둔다.
			DBUtil.dbDisconnect(conn, st, null);
		}
		return message;
	}

	// 특정 컬럼 입력(제약조건?)
	public String insert2(EmpDTO emp) {
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		String sql = """
				insert into employees(
				EMPLOYEE_ID

				, LAST_NAME
				, EMAIL

				, HIRE_DATE
				, JOB_ID ) values (?, ?, ?, ?, ?)
				""";
		try {
			conn = DBUtil.dbConnect();

			st = conn.prepareStatement(sql);
			st.setInt(1, emp.getEmployee_id());
			st.setString(2, emp.getLast_name());
			st.setString(3, emp.getEmail());
			st.setDate(4, emp.getHire_date());
			st.setString(5, emp.getJob_id());
			// result = 영향을 받은 건수 (1이 들어오면 insert 성공)
			int result = st.executeUpdate(); // insert, delete, update 기능은 executeUpdate()
			message = result + "건 입력";
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// rs 없으니까 null로 둔다.
			DBUtil.dbDisconnect(conn, st, null);
		}
		return message;
	}

	// 수정(중요)
	public String update(EmpDTO emp) {
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		StringBuffer sb = new StringBuffer("update employees set ");
		// 값만 따로 넣어주기 위한 리스트
		List<Object> valueList = new ArrayList<>();
		makeStringBuffer(emp.getFirst_name(), "first_name", sb, valueList);
		makeStringBuffer(emp.getLast_name(), "last_name", sb, valueList);
		makeStringBuffer(emp.getEmail(), "email", sb, valueList);
		makeStringBuffer(emp.getPhone_number(), "phone_number", sb, valueList);
		makeStringBuffer(emp.getHire_date(), "hire_date", sb, valueList);
		makeStringBuffer(emp.getJob_id(), "job_id", sb, valueList);
		makeStringBuffer(emp.getSalary(), "salary", sb, valueList);
		makeStringBuffer(emp.getCommission_pct(), "commission_pct", sb, valueList);
		makeStringBuffer(emp.getManager_id(), "manager_id", sb, valueList);
		makeStringBuffer(emp.getDepartment_id(), "department_id", sb, valueList);

		// 마지막,는 지우고 where절 추가
		sb.deleteCharAt(sb.length() - 1);
		sb.append(" where employee_id = ? ");
		System.out.println(sb.toString());
		String sql = sb.toString();
		// 아무 값도 안넣었을 때 고려
		if (valueList.size() == 0)
			return "수정할 데이터 입력 없음";

		// ?세팅
		try {
			conn = DBUtil.dbConnect(); // 같이 넣어주기
			st = conn.prepareStatement(sql);
			// 값 얻어주기 (get해서set)
			int i = 0;
			for (i = 0; i < valueList.size(); i++) {
				st.setObject(i + 1, valueList.get(i)); // DB는 1부터, java는 0부터 시작하므로
			}
			st.setObject(i + 1, emp.getEmployee_id());
			int result = st.executeUpdate(); // DML은 executeUpdate() -> return int값(수정 건 수)
			message = result + "건 수정";

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.dbDisconnect(conn, st, null);
		}

		return message;
	}

	private void makeStringBuffer(Object data, String colName, StringBuffer sb, List<Object> valueList) {
		if (data != "" && data != null) {
			sb.append(colName + "= ?,");
			valueList.add(data);
		}
	}

	// empId 삭제
	public String delete(int empId) {
		String message = null;
		Connection conn = null;
		PreparedStatement st = null;
		String sql = """
				delete from employees where employee_id = ?
				""";

		try {
			conn = DBUtil.dbConnect(); // 같이 넣어주기
			conn.setAutoCommit(false); // 기본은 AutoCommit()
			st = conn.prepareStatement(sql);
			st.setInt(1, empId); // 첫번째 물음표 직원 아이디 넣기
			int result = st.executeUpdate(); // ??###이거 왜
			message = result + "건 삭제";
			conn.commit();
		} catch (SQLException e) {
			try {
				conn.rollback(); // try-catch
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		} finally {
			DBUtil.dbDisconnect(conn, st, null);
		}
		return message;
	}

	private EmpDTO makeEmp(ResultSet rs) throws SQLException {
		EmpDTO emp = new EmpDTO(); // 기본 생성자

		// 테이블 그대로 set으로 넣어주기
		emp.setCommission_pct(rs.getDouble("Commission_pct"));
		emp.setDepartment_id(rs.getInt("Department_id"));
		emp.setEmail(rs.getString("Email"));
		emp.setEmployee_id(rs.getInt("Employee_id"));
		emp.setFirst_name(rs.getString("First_name"));
		emp.setHire_date(rs.getDate("Hire_date"));
		emp.setJob_id(rs.getString("Job_id"));
		emp.setLast_name(rs.getString("Last_name"));
		emp.setManager_id(rs.getInt("Manager_id"));
		emp.setPhone_number(rs.getString("Phone_number"));
		emp.setSalary(rs.getDouble("Salary"));

		return emp;
	}

//	public static void main(String[] args) {
//		List<EmpDTO> empList = new EmpDAO().selectAll();
//		EmpView.print(empList);
//
//		EmpView.print(new EmpDAO().selectById(100));
//		
//		EmpView.print(new EmpDAO().selectByDept(90));
//		
//		Date dt = DateUtil.convertSQLDate("2005-01-01");
//		EmpView.print(new EmpDAO().selectByCondition(60, "IT_PROG", 5000, dt));
//	}

}
