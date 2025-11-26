package com.shinhan.emp;

import java.sql.Date;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import com.shinhan.common.ControllerInterface;
import com.shinhan.util.DateUtil;

//사용자 요청 -> controller(메인은 controller) -> service(작업수행요청 ex-이체(출금/입금 세트로) -> dao(출금 기능, 입금 기능 하나하나 구현 -> db
//사용자 응답 <-컨트롤러가 	
//				 View를 통해서

public class EmpController implements ControllerInterface {
//	static Scanner sc = new Scanner(System.in);
	static Scanner sc;
	static EmpService empService = new EmpService();
	
	//인터페이스 필수 메소드 구현을 위해 main을 execute로 변경
	public void execute(Scanner sc) {
		//추가(메소드 static 전부 지우기)
		this.sc = sc;
		
		//중단을 위한boolean
		boolean isStop = false;
		
		while(!isStop) {
			EmpView.menu();
			//View메뉴의 작업 선택
			int job = sc.nextInt();
			//switch로 job 선택
			switch(job) {
			case 1-> {f_selectAll();}
			case 2-> {f_selectByEmpId();}
			case 3-> {f_selectByDeptId();}
			case 4-> {f_selectByCondition();}
			case 5-> {f_insert();}
			case 6-> {f_insertRequired();}
			case 7-> {f_update();}
			case 8-> {f_delete();}
			case 9-> {f_sp_call();} //프로시저 호출
			case 99-> {isStop = true;}
			default -> {System.out.println("잘못 선택");}
			}
		}
	}
	

	private void f_sp_call() {
		//in이 2개니까 2개를 입력받기
		EmpView.insertRequest("(직원 번호) : ");
		int empId = sc.nextInt();
		EmpView.insertRequest("(급여) : ");
		int salary = sc.nextInt();
		
		//job salary를 리턴받기 위한 맵
		//다 받을수 있도록 Object
		Map<String, Object> map = empService.sp_call(empId, salary);
		EmpView.print(map);
	}


	private void f_delete() {
		EmpView.insertRequest("(삭제할 직원 번호) : ");
		int empId = sc.nextInt();
		EmpDTO emp = empService.selectById(empId);
		EmpView.print(emp);
		String message = empService.deleteService(empId);
		EmpView.print(message);
	}


	private void f_update() {
		//수정하고자 하는 컬럼은 입력하고 원하지 않으면 skip
		EmpView.insertRequest("(수정할 직원 번호) : ");
		int empId = sc.nextInt();
		//원래 갖고있던 emp
		EmpDTO emp = empService.selectById(empId);
		EmpView.print(emp);
		
		//sc.next()는 공백으로 분리된 문자열을 단어로 읽기 때문에 nextline()을 써서 엔터로 넘길 수 있도록 해주자.
		//그런데 뒷부분 공백(엔터)도 같이 읽기 때문에 마지막 엔터 한번 버려줘야 한다.
		//(앞부분 nextInt()의 공백 버리기)
		sc.nextLine();
//		EmpView.insertRequest("(이름) : ");
//		String fName = sc.nextLine().trim();
//		if(fName.isEmpty()) fName = null;
//		EmpView.insertRequest("(성) : ");
//		String lName = sc.next();
//		if(lName.isEmpty()) lName = null;
		
		//입력을 새로해서 업데이트 할 emp
		EmpDTO emp2 = keyboard_insert2();
		//emp2업데이트
		emp2.setEmployee_id(empId);
		
		String message = empService.updateService(emp2);
		EmpView.print(message);
	}
	
	private EmpDTO keyboard_insert2() {
		EmpDTO emp = new EmpDTO();

		EmpView.insertRequest("( 변경할 first_name) : ");
		String fName = sc.nextLine();
		EmpView.insertRequest("(last_name) : ");
		String lName = sc.nextLine();
		EmpView.insertRequest("(email) : ");
		String email = sc.nextLine();
		EmpView.insertRequest("(phone) : ");
		String phone = sc.nextLine();
		EmpView.insertRequest("(hire_date) : ");
		//null값으로 넣도록 세팅
//		Date hdate = DateUtil.convertSQLDate(sc.nextLine());
		Date hdate = null; //초기화
		String data = sc.nextLine();
		if(!data.trim().isEmpty()) {
			hdate = DateUtil.convertSQLDate(data);
		}
		EmpView.insertRequest("(job_id) : ");
		String jobId = sc.nextLine();
		EmpView.insertRequest("(salary) : ");
//		double salary = sc.nextDouble();
//		double salary = Double.parseDouble(sc.nextLine());
		Double salary = null;
		data = sc.nextLine();
		if(!data.trim().isEmpty()) {
			salary = Double.parseDouble(data);
		}
		EmpView.insertRequest("(commission) : ");
//		double commission = sc.nextDouble();
//		double commission = Double.parseDouble(sc.nextLine());
		Double commission = null;
		data = sc.nextLine();
		if(!data.trim().isEmpty()) {
			commission = Double.parseDouble(data);
		}
		EmpView.insertRequest("(manager) : ");
//		int managerId = sc.nextInt();
//		int managerId = Integer.parseInt(sc.nextLine());
		Integer managerId = null;
		data = sc.nextLine();
		if(!data.trim().isEmpty()) {
			managerId = Integer.parseInt(data);
		}
		EmpView.insertRequest("(dept) : ");
//		int deptId = sc.nextInt();
//		int deptId = Integer.parseInt(sc.nextLine());
		Integer deptId = null;
		data = sc.nextLine();
		if(!data.trim().isEmpty()) {
			deptId = Integer.parseInt(data);
		}
		emp.setCommission_pct(commission);
		emp.setDepartment_id(deptId);
		emp.setEmail(email);
		emp.setFirst_name(fName);
		emp.setLast_name(lName);
		emp.setJob_id(jobId);
		emp.setManager_id(managerId);
		emp.setPhone_number(phone);
		emp.setSalary(salary);
		emp.setHire_date(hdate);
		
		return emp;
	}


	private void f_insertRequired() {
		//ORA-02290: check constraint (HR.EMP_SALARY_MIN) violated 에러
		//특정 삽입
		EmpView.insertRequest("(직원 번호) : ");
		int empId = sc.nextInt();
		EmpView.insertRequest("(last_name) : ");
		String lName = sc.next();
		EmpView.insertRequest("(email) : ");
		String email = sc.next();
		EmpView.insertRequest("(hire_date) : ");
		Date hdate = DateUtil.convertSQLDate(sc.next());
		EmpView.insertRequest("(job_id) : ");
		String jobId = sc.next();
		
		//생성자(순서필요) ##왜 이렇게?
		//DTO 수정 후 바뀐 부분
		//@nonnull 삭제 후 새로 넣어준 곳
		//생성자 삭제 후 기본 생성자로 만들어주고 밑에 set 해주기
//		EmpDTO emp = new EmpDTO(empId, lName, email, hdate, jobId);
		//---새롭게 추가---
		EmpDTO emp = new EmpDTO(); 
		emp.setEmployee_id(empId);
		emp.setLast_name(lName);
		emp.setEmail(email);
		emp.setHire_date(hdate);
		emp.setJob_id(jobId);
		String message = empService.insertService2(emp);
		EmpView.print(message);
		//--------------------
	}


	private void f_insert() {
		//삽입
		EmpDTO emp = new EmpDTO();
		emp = keyboard_insert();
		String message = empService.insertService(emp);
		EmpView.print(message);
	}


	private EmpDTO keyboard_insert() {
		EmpDTO emp = new EmpDTO();
		
		EmpView.insertRequest("(직원 번호) : ");
		int empId = sc.nextInt();
		EmpView.insertRequest("(first_name) : ");
		String fName = sc.next();
		EmpView.insertRequest("(last_name) : ");
		String lName = sc.next();
		EmpView.insertRequest("(email) : ");
		String email = sc.next();
		EmpView.insertRequest("(phone) : ");
		String phone = sc.next();
		EmpView.insertRequest("(hire_date) : ");
		Date hdate = DateUtil.convertSQLDate(sc.next());
		EmpView.insertRequest("(job_id) : ");
		String jobId = sc.next();
		EmpView.insertRequest("(salary) : ");
		double salary = sc.nextDouble();
		EmpView.insertRequest("(commission) : ");
		double commission = sc.nextDouble();
		EmpView.insertRequest("(manager) : ");
		int managerId = sc.nextInt();
		EmpView.insertRequest("(dept) : ");
		int deptId = sc.nextInt();
		emp.setCommission_pct(commission);
		emp.setDepartment_id(deptId);
		emp.setEmail(email);
		emp.setEmployee_id(empId);
		emp.setFirst_name(fName);
		emp.setLast_name(lName);
		emp.setJob_id(jobId);
		emp.setManager_id(managerId);
		emp.setPhone_number(phone);
		emp.setSalary(salary);
		emp.setHire_date(hdate);
		
		return emp;
	}


	private void f_selectByCondition() {
		EmpView.insertRequest("조회할 부서 ID : ");
		int deptId = sc.nextInt();
		EmpView.insertRequest("조회할 JOB ID : ");
		String jobId = sc.next();
		EmpView.insertRequest("조회할 Salary(이상) : ");
		double sal = sc.nextDouble();
		EmpView.insertRequest("조회할 입사일(yyyy-mm-dd) : ");
		String sDate = sc.next();
		Date hdate = DateUtil.convertSQLDate(sDate);
		
		List<EmpDTO> empList = empService.selectByCondition(deptId, jobId, sal, hdate);
		EmpView.print(empList);
	}


	private void f_selectByDeptId() {
		System.out.println("조회할 부서ID : ");
		int deptId = sc.nextInt();
		List<EmpDTO> empList = empService.selectByDept(deptId);
		EmpView.print(empList);
	}


	private void f_selectByEmpId() {
		EmpView.insertRequest("조회할 직원ID : ");
		int empId = sc.nextInt();
		EmpDTO emp = empService.selectById(empId);
		EmpView.print(emp);
		
	}

	private void f_selectAll() {
		EmpView.print(empService.selectAll());
	}

}
